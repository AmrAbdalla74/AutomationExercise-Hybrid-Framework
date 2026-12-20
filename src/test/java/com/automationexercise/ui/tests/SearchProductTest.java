package com.automationexercise.ui.tests;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.pages.*;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    @Test(description = "Test Case 20: Search Products and Verify Cart After Login")
    @Story("Search and Cart")
    @Description("Verify that searched products remain in the cart after login.")
    public void shouldKeepSearchedProductsInCartAfterLogin() {
        User user = UserDataFactory.createRandomUser();

        try {
            var createResponse = UserEndpoints.createAccount(user);

            Assert.assertEquals(
                    createResponse.jsonPath().getInt("responseCode"),
                    201,
                    "[Setup] Test account was not created."
            );

            HomePage homePage = new HomePage(driver);

            Assert.assertTrue(
                    homePage.isHomePageVisible(),
                    "[Home] Home page is not displayed."
            );

            ProductsPage productsPage = homePage.openProductsPage();

            Assert.assertTrue(
                    productsPage.isAllProductsPageVisible(),
                    "[Products] All Products page is not displayed."
            );

            productsPage.searchProduct("Frozen");

            Assert.assertTrue(
                    productsPage.isSearchedProductsHeadingVisible(),
                    "[Search] Searched Products heading is not displayed."
            );

            List<String> searchedNames = productsPage.getVisibleProductNames();

            Assert.assertFalse(
                    searchedNames.isEmpty(),
                    "[Search] No products were found for Frozen."
            );

            for (String name : searchedNames) {
                Assert.assertTrue(
                        name.toLowerCase().contains("frozen"),
                        "[Search] A result does not match Frozen: " + name
                );
            }

            productsPage.addProductsToCart(searchedNames.size());

            CartPage cartPage = homePage.openCartPage();
            List<String> namesBeforeLogin = cartPage.getProductNames();

            Assert.assertEquals(
                    namesBeforeLogin.size(),
                    searchedNames.size(),
                    "[Cart] Cart product count does not match search results."
            );

            Assert.assertTrue(
                    containsSameNames(namesBeforeLogin, searchedNames),
                    "[Cart] Cart products do not match the searched products."
            );

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginSignupPage();
            loginPage.login(user.getEmail(), user.getPassword());

            Assert.assertEquals(
                    homePage.getLoggedInUsername(),
                    user.getName(),
                    "[Login] Logged-in username does not match."
            );

            cartPage = homePage.openCartPage();
            List<String> namesAfterLogin = cartPage.getProductNames();

            Assert.assertEquals(
                    namesAfterLogin.size(),
                    searchedNames.size(),
                    "[Cart] Cart product count changed after login."
            );

            Assert.assertTrue(
                    containsSameNames(namesAfterLogin, searchedNames),
                    "[Cart] Searched products are missing from the cart after login."
            );

        } finally {
            UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
        }
    }

    private boolean containsSameNames(List<String> actual, List<String> expected) {
        List<String> actualSorted = new ArrayList<>(actual);
        List<String> expectedSorted = new ArrayList<>(expected);

        Collections.sort(actualSorted, String.CASE_INSENSITIVE_ORDER);
        Collections.sort(expectedSorted, String.CASE_INSENSITIVE_ORDER);

        return actualSorted.equals(expectedSorted);
    }


    @Test(description = "Test Case 21: Add review on product")
    @Story("Product Review")
    @Description("Verify that a product review can be submitted successfully.")
    public void shouldSubmitProductReview() {
        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible(),
                "[Home] Home page is not displayed."
        );

        ProductsPage productsPage = homePage.openProductsPage();

        Assert.assertTrue(
                productsPage.isAllProductsPageVisible(),
                "[Products] All Products page is not displayed."
        );

        ProductDetailsPage productDetailsPage = productsPage.openFirstProduct();

        Assert.assertTrue(
                productDetailsPage.isWriteYourReviewVisible(),
                "[Review] Write Your Review is not displayed."
        );

        String reviewName = new net.datafaker.Faker().name().fullName();
        String reviewEmail =
                "review-" + java.util.UUID.randomUUID() + "@example.com";
        String reviewText = "This is a test product review.";

        productDetailsPage
                .fillReviewForm(reviewName, reviewEmail, reviewText)
                .submitReview();

        Assert.assertEquals(
                productDetailsPage.getReviewSuccessMessage(),
                "Thank you for your review.",
                "[Review] Review success message is incorrect."
        );
    }
}
