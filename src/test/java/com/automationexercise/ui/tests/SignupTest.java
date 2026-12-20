package com.automationexercise.ui.tests;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.LoginPage;
import com.automationexercise.ui.pages.SignupPage;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private User user;

    @BeforeMethod
    public void initPage() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        user = UserDataFactory.createRandomUser();
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not visible");
        loginPage.openLoginSignupPage();
        Assert.assertTrue(
                loginPage.isNewUserSignupVisible(),
                "'New User Signup!' is not visible"
        );
    }


    @Test(
            description = "Test Case 1: Register User"
    )
    @Story("User Registration")
    @Description("Verify that a new user can successfully register an account with valid information.")
    public void registerUser() {

        signupPage = loginPage.startSignup(
                user.getName(),
                user.getEmail()
        );
        Assert.assertTrue(
                signupPage.isEnterAccountInformationVisible(),
                "'ENTER ACCOUNT INFORMATION' is not visible"
        );
        signupPage
                .fillAccountInformation(user)
                .createAccount();
        Assert.assertTrue(
                signupPage.isAccountCreatedVisible(),
                "'ACCOUNT CREATED!' is not visible"
        );
        homePage.clickContinue();
        Assert.assertEquals(
                homePage.getLoggedInUsername(),
                user.getName(),
                "Logged in username doesn't match"
        );

        homePage.clickDeleteAccount();
        Assert.assertTrue(
                homePage.isAccountDeletedVisible(),
                "'ACCOUNT DELETED!' is not visible"
        );

        homePage.clickContinue();
        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page did not appear after clicking Continue. URL: "
                        + driver.getCurrentUrl()
                        + ", title: "
                        + driver.getTitle()
        );
    }


    @Test(
            description = "Test Case 5: Register User with Existing Email"
    )
    @Story("User Registration")
    @Description("Verify that the system prevents registration when using an email address that is already registered.")
    public void registerUserWithExistingEmail() {
        try {
            Response response = UserEndpoints.createAccount(user);

            Assert.assertEquals(
                    response.jsonPath().getInt("responseCode"),
                    201,
                    "Failed to create test account"
            );
            loginPage.startSignup(user.getName(), user.getEmail());

            Assert.assertTrue(
                    loginPage.isEmailAlreadyExistsMessageVisible(),
                    "Existing email error message is not visible"
            );
        } finally {
            UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
        }
    }
}