package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.CartPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductDetailsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductQuantityTest extends BaseTest {

    @Test(description = "Test Case 13: Verify Product quantity in Cart")
    @Story("Shopping Cart")
    @Description("Verify that the cart displays the selected product with the correct quantity and total price.")
    public void shouldShowCorrectProductQuantityInCart() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );

        ProductDetailsPage productDetailsPage =
                homePage.openFirstProductDetails();

        Assert.assertTrue(
                productDetailsPage.isProductDetailsVisible(),
                "Product details page is not displayed."
        );

        String expectedProductName = productDetailsPage.getProductName();
        int unitPrice = parsePrice(productDetailsPage.getProductPrice());

        CartPage cartPage = productDetailsPage
                .setQuantity(4)
                .addToCart()
                .viewCart();

        Assert.assertEquals(
                cartPage.getProductName(0),
                expectedProductName,
                "Unexpected product in cart."
        );

        Assert.assertEquals(
                cartPage.getProductQuantity(0),
                "4",
                "Product quantity in cart is incorrect."
        );

        int expectedTotal = unitPrice * 4;
        int actualTotal = parsePrice(cartPage.getProductTotal(0));

        Assert.assertEquals(
                actualTotal,
                expectedTotal,
                "Product total price is incorrect."
        );
    }

    private int parsePrice(String price) {
        return Integer.parseInt(price.replaceAll("[^0-9]", ""));
    }
}
