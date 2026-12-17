package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;


public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        super(driver);
    }


    private final By loginSignupLink           = By.cssSelector("a[href='/login']");
    private final By loginHeading              = By.xpath("//h2[contains(text(),'Login to your account')]");
    // Login Locators
    private final By loginEmailField           = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordField        = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton               = By.cssSelector("button[data-qa='login-button']");
    private final By loggedInUsername          = By.xpath("//a[contains(.,'Logged in as')]/b");
    private final By loginErrorMessage         = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");
    private final By logoutButton              = By.cssSelector("a[href='/logout']");
    private final By signupNameField           = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailField          = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton              = By.cssSelector("button[data-qa='signup-button']");
    private final By newUserSignupHeading      = By.cssSelector(".signup-form h2");
    private final By emailAlreadyExistsMessage = By.xpath("//p[normalize-space()='Email Address already exist!']");





    public void openLoginSignupPage(){
        click(loginSignupLink);
    }

    public boolean isNewUserSignupVisible() {
        return isDisplayed(newUserSignupHeading);
    }


    public LoginPage login(String email, String password){
        send(loginEmailField, email);
        send(loginPasswordField, password);
        click(loginButton);
        return this;
    }

    public void logout() {
        click(logoutButton);
    }

    public boolean isLoginPageDisplayed() {
        try {
            return waits.waitForVisible(loginHeading).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public SignupPage startSignup(String name, String email){
        send(signupNameField, name);
        send(signupEmailField, email);
        click(signupButton);
        return new SignupPage(driver);
    }

    public boolean isEmailAlreadyExistsMessageVisible(){
        return isDisplayed(emailAlreadyExistsMessage);
    }

    public String getLoggedInUsername(){return getText(loggedInUsername);}
    public String getLoginErrorMessage(){return getText(loginErrorMessage);}
}
