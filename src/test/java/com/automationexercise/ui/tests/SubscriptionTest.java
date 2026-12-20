package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.dataFactoryUI.ContactDataFactory;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.components.SubscriptionComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionTest extends BaseTest {

    @Test(description = "Test Case 10: Verify Subscription in home page")
    @Story("Subscription")
    @Description("Verify that a user can subscribe from the home page.")
    public void shouldSubscribeFromHomePage() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isHomePageVisible(),
                "Home page is not displayed.");

        SubscriptionComponent subscription = homePage.subscription();
        subscription.scrollToSubscription();

        Assert.assertTrue(subscription.isSubscriptionVisible(),
                "'SUBSCRIPTION' section is not visible.");

        String email = ContactDataFactory.createContactData().getEmail();
        subscription.subscribe(email);

        Assert.assertTrue(subscription.isSubscriptionSuccessful(),
                "Subscription success message is not visible.");
    }
}