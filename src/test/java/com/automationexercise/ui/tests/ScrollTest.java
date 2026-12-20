package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ScrollTest extends BaseTest {

    @Test(description = "Test Case 24: Verify Scroll Up using Arrow button")
    @Story("Page Scrolling")
    public void shouldScrollUpUsingArrow() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isHomePageVisible(),
                "[Scroll] Home page is not displayed.");

        homePage.scrollToBottom();

        Assert.assertTrue(homePage.subscription().isSubscriptionInViewport(),
                "[Scroll] Subscription is not in the viewport at the bottom.");

        homePage.clickScrollUpArrow();

        Assert.assertTrue(homePage.isHeroTextInViewport(),
                "[Scroll] Hero text is not in the viewport after using the arrow.");
    }

    @Test(description = "Test Case 25: Verify Scroll Up without Arrow button")
    @Story("Page Scrolling")
    public void shouldScrollUpWithoutArrow() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(homePage.isHomePageVisible(),
                "[Scroll] Home page is not displayed.");

        homePage.scrollToBottom();

        Assert.assertTrue(homePage.subscription().isSubscriptionInViewport(),
                "[Scroll] Subscription is not in the viewport at the bottom.");

        homePage.scrollToTop();

        Assert.assertTrue(homePage.isHeroTextInViewport(),
                "[Scroll] Hero text is not in the viewport after scrolling to top.");
    }
}
