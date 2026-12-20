package com.automationexercise.ui.pages;

import com.automationexercise.ui.pages.components.CategorySidebarComponent;
import com.automationexercise.ui.pages.components.SubscriptionComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final SubscriptionComponent subscription;
    private final CategorySidebarComponent categories;

    public HomePage(WebDriver driver) {
        super(driver);
        this.subscription = new SubscriptionComponent(driver);
        this.categories = new CategorySidebarComponent(driver);
    }
    public CategorySidebarComponent categories() {
        return categories;
    }
    public SubscriptionComponent subscription() {
        return subscription;
    }

    private final By continueButton         = By.cssSelector("a[data-qa='continue-button']");
    private final By loggedInUsername       = By.xpath("//a[contains(., 'Logged in as')]/b");
    private final By deleteAccountButton    = By.cssSelector("a[href='/delete_account']");
    private final By accountDeletedHeading  = By.cssSelector("h2[data-qa='account-deleted']");
    private final By contactUsLink          = By.cssSelector("a[href='/contact_us']");
    private final By testCasesLink          = By.cssSelector("a[href='/test_cases']");
    private final By productsLink           = By.cssSelector("a[href='/products']");
    private final By cartLink               = By.cssSelector("a[href='/view_cart']");
    private final By firstViewProductLink   = By.cssSelector(".features_items .product-image-wrapper a[href*='/product_details/']");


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

    public CartPage openCartPage() {
        click(cartLink);
        return new CartPage(driver);
    }

    public ProductDetailsPage openFirstProductDetails() {
        click(firstViewProductLink);
        return new ProductDetailsPage(driver);
    }

}
