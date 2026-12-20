package com.automationexercise.api;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import com.automationexercise.config.ConfigReader;
import com.automationexercise.ui.pages.LoginPage;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserApiTest {

    private User user;

    @BeforeMethod
    public void createUserBeforeTest(){
        user = UserDataFactory.createRandomUser();
        Response response = UserEndpoints.createAccount(user);
    }

    @Test(description = "API 7: POST To Verify Login with valid details")
    @Description("Verify that a user can log in using valid email and password.")
    public void verifyLoginWithValidData(){
        Response response =
                UserEndpoints.verifyLogin(user.getEmail(), user.getPassword());
        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),200, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User exists!",
                "Unexpected response message for valid login");
    }
    @AfterMethod(alwaysRun = true)
    public void cleanUp() {
        UserEndpoints.deleteAccount(user.getEmail(), user.getPassword());
    }

    @Test(description = "API 8: POST To Verify Login without email parameter")
    @Description("Verify that login is rejected with responseCode 400 when email is missing.")
    public void verifyLoginWithoutEmailParameter(){
        Response response =
                UserEndpoints.verifyLoginWithoutEmail(ConfigReader.get("test.password"));

        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),400, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "Bad request, email or password parameter is missing in POST request.",
                "Unexpected response message when email parameter is missing");
    }

    @Test(description = "API 9: DELETE To Verify Login")
    @Description("Verify the expected response to DELETE on the login endpoint.")
    public void verifyLoginUsingDeleteMethod(){
        Response response = UserEndpoints.deleteVerifyLogin();

        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),405, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "This request method is not supported.",
                "Unexpected response message for DELETE request on login endpoint");
    }


    @Test(description = "API 10: POST To Verify Login with invalid details")
    @Description("Verify that login fails with invalid email or password.")
    public void verifyLoginWithInvalidData(){
        Response response =
                UserEndpoints.verifyLogin("notfound@example.com", "wrong-password");

        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),404, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User not found!",
                "Unexpected response message for invalid login");
    }

}
