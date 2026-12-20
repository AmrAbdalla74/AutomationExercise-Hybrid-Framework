package com.automationexercise.ui.pages;

import com.automationexercise.ui.pages.components.SubscriptionComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {
    private final SubscriptionComponent subscription;
    public CartPage(WebDriver driver) {
        super(driver);
        this.subscription = new SubscriptionComponent(driver);
    }


    private final By cartRows                   = By.cssSelector("#cart_info_table tbody tr");
    private final By proceedToCheckoutButton    = By.cssSelector("a.check_out");
    private final By registerLoginButton        = By.cssSelector("#checkoutModal a[href='/login']");

    public SubscriptionComponent subscription() {
        return subscription;
    }

    public List<WebElement> getCartRows() {
        return waits.waitForElementsMoreThan(cartRows, 0);
    }

    public String getProductName(int index) {
        return getCartRows().get(index)
                .findElement(By.cssSelector(".cart_description h4 a"))
                .getText().trim();
    }

    public String getProductPrice(int index) {
        return getCartRows().get(index)
                .findElement(By.cssSelector(".cart_price p"))
                .getText().trim();
    }

    public String getProductQuantity(int index) {
        return getCartRows().get(index)
                .findElement(By.cssSelector(".cart_quantity button"))
                .getText().trim();
    }

    public String getProductTotal(int index) {
        return getCartRows().get(index)
                .findElement(By.cssSelector(".cart_total p"))
                .getText().trim();
    }

    public CartPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        return this;
    }

    public LoginPage clickRegisterLogin() {
        click(registerLoginButton);
        return new LoginPage(driver);
    }
}
