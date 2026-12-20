package com.automationexercise.ui.pages;

import com.automationexercise.ui.dataFactoryUI.PaymentData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    private final By nameOnCard =
            By.cssSelector("input[data-qa='name-on-card']");

    private final By cardNumber =
            By.cssSelector("input[data-qa='card-number']");

    private final By cvc =
            By.cssSelector("input[data-qa='cvc']");

    private final By expiryMonth =
            By.cssSelector("input[data-qa='expiry-month']");

    private final By expiryYear =
            By.cssSelector("input[data-qa='expiry-year']");

    private final By payButton =
            By.cssSelector("button[data-qa='pay-button']");


    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public PaymentPage fillPaymentDetails(PaymentData paymentData) {
        send(nameOnCard, paymentData.getNameOnCard());
        send(cardNumber, paymentData.getCardNumber());
        send(cvc, paymentData.getCvc());
        send(expiryMonth, paymentData.getExpiryMonth());
        send(expiryYear, paymentData.getExpiryYear());
        return this;
    }

    public OrderPlacedPage payAndConfirmOrder() {
        click(payButton);
        return new OrderPlacedPage(driver);
    }


}
