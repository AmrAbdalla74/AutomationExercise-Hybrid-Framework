package com.automationexercise.ui.pages;

import com.automationexercise.api.pojo.User;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage{

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    private final By passwordField             = By.cssSelector("input[data-qa='password']");
    private final By birthDay                  = By.cssSelector("select#days");
    private final By birthMonth                = By.cssSelector("select#months");
    private final By birthYear                 = By.cssSelector("select#years");
    private final By firstName                 = By.cssSelector("input[data-qa='first_name']");
    private final By lastName                  = By.cssSelector("input[data-qa='last_name']");
    private final By company                   = By.cssSelector("input[data-qa='company']");
    private final By address1                  = By.cssSelector("input[data-qa='address']");
    private final By address2                  = By.cssSelector("input[data-qa='address2']");
    private final By country                   = By.cssSelector("select[data-qa='country']");
    private final By state                     = By.cssSelector("input[data-qa='state']");
    private final By city                      = By.cssSelector("input[data-qa='city']");
    private final By zipcode                   = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumber              = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton       = By.cssSelector("button[data-qa='create-account']");
    private final By newsletterCheckbox        = By.cssSelector("input#newsletter");
    private final By specialOffersCheckbox     = By.cssSelector("input#optin");
    private final By accountInformationHeading = By.xpath("//b[text()='Enter Account Information']");
    private final By accountCreatedHeading     = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton            = By.cssSelector("a[data-qa='continue-button']");



    public boolean isEnterAccountInformationVisible() {
        try {
            waits.waitForVisible(accountInformationHeading);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public SignupPage fillAccountInformation(User user) {

        click(By.cssSelector(
                "input[name='title'][value='" + user.getTitle() + "']"
        ));

        send(passwordField, user.getPassword());

        selectByText(birthDay, user.getBirthDate());
        selectByText(birthMonth, user.getBirthMonth());
        selectByText(birthYear, user.getBirthYear());

        checkIfNeeded(newsletterCheckbox);
        checkIfNeeded(specialOffersCheckbox);

        send(firstName, user.getFirstName());
        send(lastName, user.getLastName());
        send(company, user.getCompany());
        send(address1, user.getAddress1());
        send(address2, user.getAddress2());
        selectByText(country, user.getCountry());
        send(state, user.getState());
        send(city, user.getCity());
        send(zipcode, user.getZipCode());
        send(mobileNumber, user.getMobileNumber());

        return this;
    }

    private void checkIfNeeded(By checkbox) {
        if (!waits.waitForVisible(checkbox).isSelected()) {
            click(checkbox);
        }
    }

    public void createAccount() {
        click(createAccountButton);
    }

    public boolean isAccountCreatedVisible(){
        return isDisplayed(accountCreatedHeading);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
