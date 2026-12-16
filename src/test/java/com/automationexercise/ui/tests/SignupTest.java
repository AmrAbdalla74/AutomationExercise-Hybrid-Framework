package com.automationexercise.ui.tests;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.pojo.User;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.LoginPage;
import com.automationexercise.ui.pages.SignupPage;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private User user;

    @BeforeMethod
    public void initPage(){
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
        Assert.assertTrue(signupPage.isEnterAccountInformationVisible());

        signupPage
                .fillAccountInformation(user)
                .createAccount();
        Assert.assertTrue(signupPage.isAccountCreatedVisible());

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
        Assert.assertTrue(homePage.isHomePageVisible());
    }
}