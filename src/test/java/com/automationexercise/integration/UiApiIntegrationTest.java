package com.automationexercise.integration;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.LoginPage;
import com.automationexercise.ui.pages.SignupPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UiApiIntegrationTest extends BaseTest {

    @Test(description = "Integration: Verify UI registration data through API")
    @Story("UI and API Integration")
    @Description("Register through the UI and verify saved user data through the API.")
    public void shouldPersistUiRegistrationDataOnServer() {
        User user = UserDataFactory.createRandomUser();

        try {
            HomePage homePage = new HomePage(driver);

            Assert.assertTrue(
                    homePage.isHomePageVisible(),
                    "[Home] Home page is not displayed."
            );

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginSignupPage();

            SignupPage signupPage =
                    loginPage.startSignup(user.getName(), user.getEmail());

            Assert.assertTrue(
                    signupPage.isEnterAccountInformationVisible(),
                    "[Signup] Account information form is not displayed."
            );

            signupPage.fillAccountInformation(user).createAccount();

            Assert.assertTrue(
                    signupPage.isAccountCreatedVisible(),
                    "[Signup] Account was not created."
            );

            Response response = UserEndpoints.getUser(user.getEmail());

            Assert.assertEquals(
                    response.jsonPath().getInt("responseCode"),
                    200,
                    "[API] User details were not returned."
            );

            SoftAssert softAssert = new SoftAssert();

            softAssert.assertEquals(
                    response.jsonPath().getString("user.name"),
                    user.getName(),
                    "[API] Name mismatch."
            );

            softAssert.assertEquals(
                    response.jsonPath().getString("user.email"),
                    user.getEmail(),
                    "[API] Email mismatch."
            );

            softAssert.assertEquals(
                    response.jsonPath().getString("user.city"),
                    user.getCity(),
                    "[API] City mismatch."
            );

            softAssert.assertEquals(
                    response.jsonPath().getString("user.country"),
                    user.getCountry(),
                    "[API] Country mismatch."
            );

            softAssert.assertEquals(
                    response.jsonPath().getString("user.birth_year"),
                    user.getBirthYear(),
                    "[API] Birth year mismatch."
            );

            softAssert.assertAll();

        } finally {
            UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
        }
    }
}
