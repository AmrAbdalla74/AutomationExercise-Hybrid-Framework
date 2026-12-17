package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By continueButton         = By.cssSelector("a[data-qa='continue-button']");
    private final By loggedInUsername       = By.xpath("//a[contains(., 'Logged in as')]/b");
    private final By deleteAccountButton    = By.cssSelector("a[href='/delete_account']");
    private final By accountDeletedHeading  = By.cssSelector("h2[data-qa='account-deleted']");
    private final By contactUsLink          = By.cssSelector("a[href='/contact_us']");
    private final By testCasesLink          = By.cssSelector("a[href='/test_cases']");
    private final By productsLink           = By.cssSelector("a[href='/products']");


    public boolean isHomePageVisible() {
        return driver.getTitle().contains("Automation Exercise");
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage(driver);
    }

    public String getLoggedInUsername() {
        return getText(loggedInUsername);
    }

    public void clickDeleteAccount() {
        click(deleteAccountButton);
    }

    public boolean isAccountDeletedVisible() {
        return isDisplayed(accountDeletedHeading);
    }

    public ContactUsPage openContactUsPage() {
        click(contactUsLink);
        return new ContactUsPage(driver);
    }
    public TestCasesPage openTestCasesPage() {
        click(testCasesLink);
        return new TestCasesPage(driver);
    }

    public ProductsPage openProductsPage() {
        click(productsLink);
        return new ProductsPage(driver);
    }

}
