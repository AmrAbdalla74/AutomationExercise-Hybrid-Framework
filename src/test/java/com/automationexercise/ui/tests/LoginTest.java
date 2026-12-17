package com.automationexercise.ui.tests;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.config.ConfigReader;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.LoginPage;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private User user;

    @BeforeMethod
    public void initPage(){

        user = UserDataFactory.createRandomUser();
        Response response = UserEndpoints.createAccount(user);
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Unexpected HTTP status while creating test account"
        );

        loginPage = new LoginPage(driver);
        loginPage.openLoginSignupPage();
    }


    @Test(
            description = "Test Case 2: Login User with correct email and password"
    )
    @Story("Login with Valid Credentials")
    @Description("Verify that a registered user can successfully log in using valid credentials.")
    public void loginWithValidData(){
            loginPage.login(
                    user.getEmail(),
                    user.getPassword()
            );
            Assert.assertEquals(
                    loginPage.getLoggedInUsername(),
                    user.getName(),
                    "Logged in username doesn't match"
            );
    }

    @Test(
            description = "Test Case 3: Login User with incorrect email and password"
    )
    @Story("Login with Invalid Credentials")
    @Description("Verify that the system displays an error message when the user enters invalid login credentials.")
    public void loginWithInvalidData(){
        loginPage.login(
                ConfigReader.get("invalidEmail"),
                ConfigReader.get("invalidPassword")
        );
        Assert.assertEquals(
                loginPage.getLoginErrorMessage(),
                "Your email or password is incorrect!"
        );
    }


    @Test(
            description = "Test Case 4: Logout User"
    )
    @Story("Logout")
    @Description("Verify that a logged-in user can successfully log out of the application.")
    public void logoutAfterSuccessfulLogin(){
        loginPage.login(
                user.getEmail(),
                user.getPassword()
        );
        loginPage.logout();
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "User was not redirected to Login page after logout"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUp() {
        if (user != null) {
            UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
        }
    }
}
