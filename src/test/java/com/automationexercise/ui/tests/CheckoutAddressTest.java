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

public class CheckoutAddressTest extends BaseTest {

    @Test(description = "Test Case 23: Verify address details in checkout page")
    @Story("Checkout Address")
    @Description("Verify delivery and billing addresses match the registered user.")
    public void shouldVerifyCheckoutAddresses() {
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

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginSignupPage();
            loginPage.login(user.getEmail(), user.getPassword());

            Assert.assertEquals(
                    homePage.getLoggedInUsername(),
                    user.getName(),
                    "[Login] Logged-in username does not match."
            );

            ProductsPage productsPage = homePage.openProductsPage();
            productsPage.addProductToCart(0).continueShopping();

            CartPage cartPage = homePage.openCartPage();

            Assert.assertFalse(
                    cartPage.getCartRows().isEmpty(),
                    "[Cart] No products are displayed."
            );

            cartPage.proceedToCheckout();
            CheckoutPage checkoutPage = new CheckoutPage(driver);

            Assert.assertTrue(
                    checkoutPage.isCheckoutVisible(),
                    "[Checkout] Checkout page is not displayed."
            );

            assertAddressMatchesUser(
                    checkoutPage.getDeliveryAddress(),
                    user,
                    "Delivery"
            );

            assertAddressMatchesUser(
                    checkoutPage.getBillingAddress(),
                    user,
                    "Billing"
            );

            homePage.clickDeleteAccount();

            Assert.assertTrue(
                    homePage.isAccountDeletedVisible(),
                    "[Cleanup] Account-deleted message is not displayed."
            );

            homePage.clickContinue();

        } finally {
            UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
        }
    }

    private void assertAddressMatchesUser(
            String address,
            User user,
            String addressType
    ) {
        Assert.assertTrue(address.contains(user.getAddress1()),
                "[" + addressType + "] Address1 does not match.");
        Assert.assertTrue(address.contains(user.getCity()),
                "[" + addressType + "] City does not match.");
        Assert.assertTrue(address.contains(user.getState()),
                "[" + addressType + "] State does not match.");
        Assert.assertTrue(address.contains(user.getZipCode()),
                "[" + addressType + "] Zipcode does not match.");
        Assert.assertTrue(address.contains(user.getCountry()),
                "[" + addressType + "] Country does not match.");
    }
}
