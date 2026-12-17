package com.automationexercise.ui.tests;

import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.HomePage;
import com.automationexercise.ui.pages.ProductsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchProductTest extends BaseTest {

    @Test(description = "Test Case 9: Search Product")
    @Story("Product Search")
    @Description("Verify that the user can search for a product and view the matching search results.")
    public void shouldShowProductsMatchingSearch() {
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

        String searchTerm = "top";
        productsPage.searchProduct(searchTerm);

        Assert.assertTrue(
                productsPage.isSearchedProductsHeadingVisible(),
                "'SEARCHED PRODUCTS' heading is not displayed."
        );

        Assert.assertTrue(
                productsPage.areSearchResultsVisible(),
                "No search results are displayed."
        );
    }
}
