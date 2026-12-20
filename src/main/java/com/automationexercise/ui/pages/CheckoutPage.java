package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.stream.Collectors;

public class CheckoutPage extends BasePage {

    private final By deliveryAddress    = By.cssSelector("#address_delivery");
    private final By orderRows          = By.cssSelector("#cart_info tbody tr");
    private final By commentField       = By.cssSelector("textarea[name='message']");
    private final By placeOrderButton   = By.cssSelector("a[href='/payment']");
    private final By orderProductNames  = By.cssSelector("#cart_info td.cart_description h4 a");
    private final By billingAddress     = By.cssSelector("#address_invoice");


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCheckoutVisible() {
        return isDisplayed(deliveryAddress)
                && !waits.waitForElementsMoreThan(orderRows, 0).isEmpty();
    }

    public String getDeliveryAddress() {
        return getText(deliveryAddress);
    }

    public List<String> getOrderProductNames() {
        return waits.waitForElementsMoreThan(orderProductNames, 0)
                .stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }

    public CheckoutPage enterComment(String comment) {
        send(commentField, comment);
        return this;
    }

    public PaymentPage clickPlaceOrder() {
        click(placeOrderButton);
        return new PaymentPage(driver);
    }

    public String getBillingAddress() {
        return getText(billingAddress);
    }
}
