package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.CartPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductsPage;
import com.automationexercise.ui.pages.components.RecommendedItemsComponent;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;


public class RecommendedItemsTest extends BaseTest {

    @Test(description = "Test Case 22: Add to cart from Recommended items")
    @Story("Recommended Products")
    @Description("Verify a recommended product can be added to the cart.")
    public void shouldAddRecommendedProductToCart() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "[Home] Home page is not displayed."
        );

        RecommendedItemsComponent recommended = homePage.recommendedItems();
        recommended.scrollToRecommendedItems();

        Assert.assertTrue(
                recommended.isRecommendedItemsVisible(),
                "[Recommended] Recommended Items section is not displayed."
        );

        String productName = recommended.getFirstVisibleItemName();

        recommended.addFirstVisibleItemToCart();

        CartPage cartPage = new ProductsPage(driver).viewCart();

        Assert.assertEquals(
                cartPage.getCartRows().size(),
                1,
                "[Cart] Expected one recommended product in the cart."
        );

        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "[Cart] Cart product does not match the recommended product."
        );
    }
}
