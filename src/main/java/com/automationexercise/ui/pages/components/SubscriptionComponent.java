package com.automationexercise.ui.pages.components;

import com.automationexercise.ui.waits.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SubscriptionComponent {

    private final WebDriver driver;
    private final WaitUtils waits;

    private final By subscriptionHeading =
            By.xpath("//h2[normalize-space()='Subscription']");

    private final By emailInput =
            By.cssSelector("input#susbscribe_email");

    private final By subscribeButton =
            By.cssSelector("button#subscribe");

    private final By successMessage =
            By.cssSelector("div#success-subscribe");

    public SubscriptionComponent(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
    }

    public SubscriptionComponent scrollToSubscription() {
        WebElement heading = waits.waitForVisible(subscriptionHeading);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                heading
        );
        return this;
    }

    public boolean isSubscriptionVisible() {
        return waits.waitForVisible(subscriptionHeading).isDisplayed();
    }

    public SubscriptionComponent subscribe(String email) {
        waits.waitForVisible(emailInput).sendKeys(email);
        waits.waitForVisible(subscribeButton).click();
        return this;
    }

    public boolean isSubscriptionSuccessful() {
        return waits.waitForVisible(successMessage).isDisplayed();
    }

    public boolean isSubscriptionInViewport() {
        WebElement element = waits.waitForVisible(subscriptionHeading);

        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "const r = arguments[0].getBoundingClientRect();" +
                        "return r.top >= 0 && r.bottom <= window.innerHeight;",
                element
        );
    }
}
