package com.automationexercise.ui.pages;

import com.automationexercise.ui.pages.components.SubscriptionComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {
    private final SubscriptionComponent subscription;
    public CartPage(WebDriver driver) {
        super(driver);
        this.subscription = new SubscriptionComponent(driver);
    }


    private final By cartRows                   = By.cssSelector("#cart_info_table tbody tr");
    private final By proceedToCheckoutButton    = By.cssSelector("a.check_out");
    private final By registerLoginButton        = By.cssSelector("#checkoutModal a[href='/login']");
    private final By removeButtons              = By.cssSelector("a.cart_quantity_delete");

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

    public CartPage removeProduct(int index) {
        List<WebElement> rows = getCartRows();
        WebElement row = rows.get(index);

        row.findElement(By.cssSelector("a.cart_quantity_delete")).click();
        waits.waitForInvisibility(row);

        return this;
    }

    public List<String> getProductNames() {
        return getCartRows()
                .stream()
                .map(row -> row.findElement(
                        By.cssSelector(".cart_description h4 a")
                ).getText().trim())
                .collect(Collectors.toList());
    }
}
