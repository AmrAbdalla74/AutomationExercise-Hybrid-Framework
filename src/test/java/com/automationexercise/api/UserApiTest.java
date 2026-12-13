package com.automationexercise.api;

import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.config.ConfigReader;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserApiTest {

    @Test(
            testName="API 7: POST To Verify Login with valid details",
            description = "Verify that a user can successfully log in using valid email and password."
    )
    public void verifyLoginWithValidData(){
        Response response =
                UserEndpoints.verifyLogin(ConfigReader.get("test.email"),ConfigReader.get("test.password"));

        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),200, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User exists!",
                "Unexpected response message for valid login");
    }

    @Test(
            testName="API 8: POST To Verify Login without email parameter",
            description = "Verify that login is rejected with responseCode 400 when email is missing"
    )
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

    @Test(
            testName="API 9: DELETE To Verify Login",
            description = "Verify that the API handles a DELETE request to the login endpoint with the expected response."
    )
    public void verifyLoginUsingDeleteMethod(){
        Response response = UserEndpoints.deleteVerifyLogin();

        Assert.assertEquals(response.getStatusCode(),200,"Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"),405, "Unexpected responseCode");
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "This request method is not supported.",
                "Unexpected response message for DELETE request on login endpoint");
    }


    @Test(
            testName = "API 10: POST To Verify Login with invalid details",
            description = "Verify that login fails when invalid email or password credentials are provided."
    )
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
