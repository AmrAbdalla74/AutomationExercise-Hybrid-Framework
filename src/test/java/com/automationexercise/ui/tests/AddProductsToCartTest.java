package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.CartPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddProductsToCartTest extends BaseTest {

    @Test(description = "Test Case 12: Add Products in Cart")
    @Story("Shopping Cart")
    @Description("Verify that the user can add multiple products to the shopping cart successfully.")
    public void shouldAddTwoProductsToCart() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );

        ProductsPage productsPage = homePage.openProductsPage();

        productsPage.addProductToCart(0).continueShopping();
        productsPage.addProductToCart(1);

        CartPage cartPage = productsPage.viewCart();

        Assert.assertEquals(cartPage.getCartRows().size(), 2,
                "Cart should contain two products.");

        Assert.assertEquals(cartPage.getProductName(0), "Blue Top");
        Assert.assertEquals(cartPage.getProductPrice(0), "Rs. 500");
        Assert.assertEquals(cartPage.getProductQuantity(0), "1");
        Assert.assertEquals(cartPage.getProductTotal(0), "Rs. 500");

        Assert.assertEquals(cartPage.getProductName(1), "Men Tshirt");
        Assert.assertEquals(cartPage.getProductPrice(1), "Rs. 400");
        Assert.assertEquals(cartPage.getProductQuantity(1), "1");
        Assert.assertEquals(cartPage.getProductTotal(1), "Rs. 400");
    }
}