package com.automationexercise.api;

import com.automationexercise.api.DataFactory.UserDataFactory;
import com.automationexercise.api.endpoints.UserEndpoints;
import com.automationexercise.api.pojo.User;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserAccountApiTest {


//    Helper Method

    private User createTestUser() {

        User userPayload = UserDataFactory.createRandomUser();

        Response response = UserEndpoints.createAccount(userPayload);

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                201,
                "Failed to create test account"
        );

        return userPayload;
    }

    private void deleteTestUser(User userPayload) {

        UserEndpoints.deleteAccount(
                userPayload.getEmail(),
                userPayload.getPassword()
        );
    }

    @Test(
            testName = "API 11: POST To Create/Register User Account",
            description = "Verify that a new user account can be successfully created using valid registration details."
    )
    public void createUserAccount() {

        User userPayload = UserDataFactory.createRandomUser();
        try {
            Response response = UserEndpoints.createAccount(userPayload);

            Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
            Assert.assertEquals(response.jsonPath().getInt("responseCode"), 201, "Unexpected responseCode");
            Assert.assertEquals(
                    response.jsonPath().getString("message"),
                    "User created!",
                    "Unexpected response message when creating a new user account");
        } finally {
            deleteTestUser(userPayload);
        }
    }


    @Test(
            testName = "API 12: DELETE METHOD To Delete User Account",
            description = "Verify that an existing user account can be successfully deleted using valid email and password."
    )
    public void deleteUserAccount() {

        User userPayload = createTestUser();

        Response deleteResponse =
                UserEndpoints.deleteAccount(
                        userPayload.getEmail(),
                        userPayload.getPassword()
                );

        Assert.assertEquals(deleteResponse.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(deleteResponse.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");
        Assert.assertEquals(
                deleteResponse.jsonPath().getString("message"),
                "Account deleted!",
                "Unexpected response message when deleting a user account");
    }

    @Test(
            testName = "API 13: PUT METHOD To Update User Account",
            description = "Verify that an existing user account can be successfully updated using valid user details."
    )
    public void updateUserAccount() {

        User userPayload = createTestUser();

        try {
            String newCity = "Alexandria";
            userPayload.setCity(newCity);
            Response updateResponse = UserEndpoints.updateAccount(userPayload);

            Assert.assertEquals(updateResponse.getStatusCode(), 200, "Unexpected HTTP status code");
            Assert.assertEquals(updateResponse.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");
            Assert.assertEquals(
                    updateResponse.jsonPath().getString("message"),
                    "User updated!",
                    "Unexpected response message when updating an existing user account");

            Response getResponse = UserEndpoints.getUser(userPayload.getEmail());
            Assert.assertEquals(
                    getResponse.jsonPath().getString("user.city"),
                    newCity,
                    "User city was not updated successfully"
            );

        } finally {
            deleteTestUser(userPayload);
        }
    }

    @Test(
            testName = "API 14: GET user account detail by email",
            description = "Verify that user account details can be successfully retrieved using a valid email address."
    )
    public void getUserAccountDetailByEmail() {

        User userPayload = createTestUser();

        try {
            Response response = UserEndpoints.getUser(userPayload.getEmail());

            Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
            Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");

            Assert.assertEquals(
                    response.jsonPath().getString("user.name"),
                    userPayload.getName(),
                    "Unexpected user name"
            );

            Assert.assertEquals(
                    response.jsonPath().getString("user.email"),
                    userPayload.getEmail(),
                    "Unexpected user email"
            );
        } finally {
            deleteTestUser(userPayload);
        }
    }
}



