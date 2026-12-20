package com.automationexercise.ui.tests;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.ui.base.BaseTest;
import com.automationexercise.ui.dataFactoryUI.PaymentData;
import com.automationexercise.ui.dataFactoryUI.PaymentDataFactory;
import com.automationexercise.ui.pages.*;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderTest extends BaseTest {

    @Test(description = "Test Case 14: Place Order - Register while Checkout")
    @Story("Checkout and Order")
    @Description("Register during checkout, place an order, then delete the account.")
    public void shouldRegisterDuringCheckoutAndPlaceOrder() {
        User user = UserDataFactory.createRandomUser();
        PaymentData paymentData = PaymentDataFactory.createPaymentData();

        try {
            HomePage homePage = new HomePage(driver);

            Assert.assertTrue(
                    homePage.isHomePageVisible(),
                    "[Home] Home page is not displayed."
            );

            ProductsPage productsPage = homePage.openProductsPage();
            productsPage.addProductToCart(0).continueShopping();

            CartPage cartPage = homePage.openCartPage();
            cartPage.proceedToCheckout();
            LoginPage loginPage = cartPage.clickRegisterLogin();

            SignupPage signupPage =
                    loginPage.startSignup(user.getName(), user.getEmail());

            Assert.assertTrue(
                    signupPage.isEnterAccountInformationVisible(),
                    "[Signup] Account information form is not displayed."
            );

            signupPage.fillAccountInformation(user).createAccount();

            Assert.assertTrue(
                    signupPage.isAccountCreatedVisible(),
                    "[Signup] Account was not created."
            );

            signupPage.clickContinue();

            Assert.assertEquals(
                    homePage.getLoggedInUsername(),
                    user.getName(),
                    "[Home] Logged-in username does not match."
            );

            cartPage = homePage.openCartPage();
            cartPage.proceedToCheckout();

            CheckoutPage checkoutPage = new CheckoutPage(driver);

            Assert.assertTrue(
                    checkoutPage.isCheckoutVisible(),
                    "[Checkout] Checkout page or order details are not displayed."
            );

            String deliveryAddress = checkoutPage.getDeliveryAddress();

            Assert.assertTrue(deliveryAddress.contains(user.getAddress1()),
                    "[Checkout] Delivery address does not contain address1.");
            Assert.assertTrue(deliveryAddress.contains(user.getCity()),
                    "[Checkout] Delivery address does not contain the city.");
            Assert.assertTrue(deliveryAddress.contains(user.getState()),
                    "[Checkout] Delivery address does not contain the state.");
            Assert.assertTrue(deliveryAddress.contains(user.getZipCode()),
                    "[Checkout] Delivery address does not contain the zipcode.");
            Assert.assertTrue(deliveryAddress.contains(user.getCountry()),
                    "[Checkout] Delivery address does not contain the country.");

            Assert.assertFalse(
                    checkoutPage.getOrderProductNames().isEmpty(),
                    "[Checkout] No products are shown in the order review."
            );

            PaymentPage paymentPage = checkoutPage
                    .enterComment("Please deliver the order.")
                    .clickPlaceOrder();

            OrderPlacedPage orderPlacedPage = paymentPage
                    .fillPaymentDetails(paymentData)
                    .payAndConfirmOrder();

            Assert.assertTrue(
                    orderPlacedPage.isOrderPlaced(),
                    "[Payment] Order Placed heading is not displayed."
            );

            Assert.assertEquals(
                    orderPlacedPage.getConfirmationMessage(),
                    "Congratulations! Your order has been confirmed!",
                    "[Payment] Confirmation message is incorrect."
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


    @Test(description = "Test Case 15: Place Order - Register before Checkout")
    @Story("Checkout and Order")
    @Description("Register before checkout, place an order, then delete the account.")
    public void shouldRegisterBeforeCheckoutAndPlaceOrder() {
        User user = UserDataFactory.createRandomUser();
        PaymentData paymentData = PaymentDataFactory.createPaymentData();

        try {
            HomePage homePage = new HomePage(driver);

            Assert.assertTrue(
                    homePage.isHomePageVisible(),
                    "[Home] Home page is not displayed."
            );

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginSignupPage();

            Assert.assertTrue(
                    loginPage.isNewUserSignupVisible(),
                    "[Signup] New User Signup section is not displayed."
            );

            SignupPage signupPage =
                    loginPage.startSignup(user.getName(), user.getEmail());

            Assert.assertTrue(
                    signupPage.isEnterAccountInformationVisible(),
                    "[Signup] Account information form is not displayed."
            );

            signupPage.fillAccountInformation(user).createAccount();

            Assert.assertTrue(
                    signupPage.isAccountCreatedVisible(),
                    "[Signup] Account was not created."
            );

            signupPage.clickContinue();

            Assert.assertEquals(
                    homePage.getLoggedInUsername(),
                    user.getName(),
                    "[Home] Logged-in username does not match."
            );

            ProductsPage productsPage = homePage.openProductsPage();
            productsPage.addProductToCart(0).continueShopping();

            CartPage cartPage = homePage.openCartPage();

            Assert.assertFalse(
                    cartPage.getCartRows().isEmpty(),
                    "[Cart] No products are displayed in the cart."
            );

            cartPage.proceedToCheckout();

            CheckoutPage checkoutPage = new CheckoutPage(driver);

            Assert.assertTrue(
                    checkoutPage.isCheckoutVisible(),
                    "[Checkout] Address or order details are not displayed."
            );

            String deliveryAddress = checkoutPage.getDeliveryAddress();

            Assert.assertTrue(deliveryAddress.contains(user.getAddress1()),
                    "[Checkout] Delivery address does not contain address1.");
            Assert.assertTrue(deliveryAddress.contains(user.getCity()),
                    "[Checkout] Delivery address does not contain the city.");
            Assert.assertTrue(deliveryAddress.contains(user.getState()),
                    "[Checkout] Delivery address does not contain the state.");
            Assert.assertTrue(deliveryAddress.contains(user.getZipCode()),
                    "[Checkout] Delivery address does not contain the zipcode.");
            Assert.assertTrue(deliveryAddress.contains(user.getCountry()),
                    "[Checkout] Delivery address does not contain the country.");

            Assert.assertFalse(
                    checkoutPage.getOrderProductNames().isEmpty(),
                    "[Checkout] No products are shown in the order review."
            );

            PaymentPage paymentPage = checkoutPage
                    .enterComment("Please deliver the order.")
                    .clickPlaceOrder();

            OrderPlacedPage orderPlacedPage = paymentPage
                    .fillPaymentDetails(paymentData)
                    .payAndConfirmOrder();

            Assert.assertTrue(
                    orderPlacedPage.isOrderPlaced(),
                    "[Payment] Order Placed heading is not displayed."
            );

            Assert.assertEquals(
                    orderPlacedPage.getConfirmationMessage(),
                    "Congratulations! Your order has been confirmed!",
                    "[Payment] Confirmation message is incorrect."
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


    @Test(description = "Test Case 16: Place Order - Login before Checkout")
    @Story("Checkout and Order")
    @Description("Create an account through the API, log in through the UI, and place an order.")
    public void shouldLoginBeforeCheckoutAndPlaceOrder(){
        User user = UserDataFactory.createRandomUser();
        PaymentData paymentData = PaymentDataFactory.createPaymentData();

        try {
            Response createResponse = UserEndpoints.createAccount(user);

            Assert.assertEquals(
                    createResponse.getStatusCode(),
                    200,
                    "[Setup] Unexpected HTTP status while creating the account."
            );
            Assert.assertEquals(
                    createResponse.jsonPath().getInt("responseCode"),
                    201,
                    "[Setup] Account was not created through the API."
            );

            HomePage homePage = new HomePage(driver);

            Assert.assertTrue(
                    homePage.isHomePageVisible(),
                    "[Home] Home page is not displayed."
            );

            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginSignupPage();

            Assert.assertTrue(
                    loginPage.isLoginPageDisplayed(),
                    "[Login] Login page is not displayed."
            );

            loginPage.login(user.getEmail(), user.getPassword());

            Assert.assertEquals(
                    homePage.getLoggedInUsername(),
                    user.getName(),
                    "[Home] Logged-in username does not match."
            );

            ProductsPage productsPage = homePage.openProductsPage();
            productsPage.addProductToCart(0).continueShopping();

            CartPage cartPage = homePage.openCartPage();

            Assert.assertFalse(
                    cartPage.getCartRows().isEmpty(),
                    "[Cart] No products are displayed in the cart."
            );

            cartPage.proceedToCheckout();

            CheckoutPage checkoutPage = new CheckoutPage(driver);

            Assert.assertTrue(
                    checkoutPage.isCheckoutVisible(),
                    "[Checkout] Address or order details are not displayed."
            );

            String deliveryAddress = checkoutPage.getDeliveryAddress();

            Assert.assertTrue(deliveryAddress.contains(user.getAddress1()),
                    "[Checkout] Delivery address does not contain address1.");
            Assert.assertTrue(deliveryAddress.contains(user.getCity()),
                    "[Checkout] Delivery address does not contain the city.");
            Assert.assertTrue(deliveryAddress.contains(user.getState()),
                    "[Checkout] Delivery address does not contain the state.");
            Assert.assertTrue(deliveryAddress.contains(user.getZipCode()),
                    "[Checkout] Delivery address does not contain the zipcode.");
            Assert.assertTrue(deliveryAddress.contains(user.getCountry()),
                    "[Checkout] Delivery address does not contain the country.");

            Assert.assertFalse(
                    checkoutPage.getOrderProductNames().isEmpty(),
                    "[Checkout] No products are shown in the order review."
            );

            PaymentPage paymentPage = checkoutPage
                    .enterComment("Please deliver the order.")
                    .clickPlaceOrder();

            OrderPlacedPage orderPlacedPage = paymentPage
                    .fillPaymentDetails(paymentData)
                    .payAndConfirmOrder();

            Assert.assertTrue(
                    orderPlacedPage.isOrderPlaced(),
                    "[Payment] Order Placed heading is not displayed."
            );
            Assert.assertEquals(
                    orderPlacedPage.getConfirmationMessage(),
                    "Congratulations! Your order has been confirmed!",
                    "[Payment] Confirmation message is incorrect."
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
}
