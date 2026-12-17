package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductDetailsPage;
import com.automationexercise.ui.pages.ProductsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    @Test(description = "Test Case 8: Verify All Products and Product Detail Page")
    @Story("Products")
    @Description("Verify that all products are displayed and the user can navigate to a product detail page.")
    public void shouldDisplayFirstProductDetails() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "Home page is not displayed."
        );

        ProductsPage productsPage = homePage.openProductsPage();

        Assert.assertTrue(
                productsPage.isAllProductsPageVisible(),
                "'ALL PRODUCTS' page is not displayed."
        );
        Assert.assertTrue(
                productsPage.areProductsVisible(),
                "Products list is not visible."
        );

        ProductDetailsPage detailsPage = productsPage.openFirstProduct();

        Assert.assertTrue(
                detailsPage.isProductDetailsVisible(),
                "Product details page is not displayed."
        );
        Assert.assertFalse(detailsPage.getProductName().isBlank(), "Product name is missing.");
        Assert.assertFalse(detailsPage.getCategory().isBlank(), "Product category is missing.");
        Assert.assertFalse(detailsPage.getPrice().isBlank(), "Product price is missing.");
        Assert.assertFalse(detailsPage.getAvailability().isBlank(), "Product availability is missing.");
        Assert.assertFalse(detailsPage.getCondition().isBlank(), "Product condition is missing.");
        Assert.assertFalse(detailsPage.getBrand().isBlank(), "Product brand is missing.");
    }
}
