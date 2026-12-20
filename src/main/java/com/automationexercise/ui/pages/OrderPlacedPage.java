package com.automationexercise.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPlacedPage extends BasePage {

    private final By orderPlacedHeading =
            By.cssSelector("h2[data-qa='order-placed'] b");

    private final By confirmationMessage =
            By.xpath("//p[normalize-space()='Congratulations! Your order has been confirmed!']");

    public OrderPlacedPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOrderPlaced() {
        return driver.findElement(orderPlacedHeading).isDisplayed();
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }
}
