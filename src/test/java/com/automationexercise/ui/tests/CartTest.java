package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.CartPage;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    @Test(description = "Test Case 17: Remove Products From Cart")
    @Story("Cart")
    @Description("Verify that a selected product can be removed from the cart.")
    public void shouldRemoveSelectedProductFromCart() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "[Home] Home page is not displayed."
        );

        ProductsPage productsPage = homePage.openProductsPage();

        List<String> productNames = productsPage.getVisibleProductNames();

        Assert.assertTrue(
                productNames.size() >= 2,
                "[Products] Fewer than two products are available."
        );

        String firstProductName = productNames.get(0);
        String secondProductName = productNames.get(1);

        productsPage.addProductToCart(0).continueShopping();
        productsPage.addProductToCart(1).continueShopping();

        CartPage cartPage = homePage.openCartPage();

        Assert.assertEquals(
                cartPage.getCartRows().size(),
                2,
                "[Cart] Expected two products before removal."
        );

        Assert.assertEquals(
                cartPage.getProductName(0),
                firstProductName,
                "[Cart] The first product does not match."
        );

        Assert.assertEquals(
                cartPage.getProductName(1),
                secondProductName,
                "[Cart] The second product does not match."
        );

        cartPage.removeProduct(0);

        Assert.assertEquals(
                cartPage.getCartRows().size(),
                1,
                "[Cart] Expected one product after removal."
        );

        Assert.assertEquals(
                cartPage.getProductName(0),
                secondProductName,
                "[Cart] The remaining product is not the second product."
        );
    }
}
