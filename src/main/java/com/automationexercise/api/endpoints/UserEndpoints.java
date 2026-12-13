package com.automationexercise.api.endpoints;

import com.automationexercise.api.base.BaseApi;
import com.automationexercise.api.pojo.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndpoints extends BaseApi {

    public static Response verifyLogin(String email, String password){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParam("email", email)
                        .formParam("password", password)

                .when()
                        .post(Routes.VERIFY_LOGIN);
        return response;
    }

    public static Response verifyLoginWithoutEmail(String password){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParam("password", password)
                .when()
                        .post(Routes.VERIFY_LOGIN);
        return response;
    }

    public static Response deleteVerifyLogin(){
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .delete(Routes.VERIFY_LOGIN);
        return response;
    }

    public static Response createAccount(User userPayload){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParams(userPayload.toFormParams())
                .when()
                        .post(Routes.CREATE_ACCOUNT);
        return response;
    }

    public static Response deleteAccount(String email, String password){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParam("email",email)
                        .formParam("password", password)
                .when()
                        .delete(Routes.DELETE_ACCOUNT);
        return response;
    }

    public static Response updateAccount(User userPayload){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParams(userPayload.toFormParams())
                .when()
                        .put(Routes.UPDATE_ACCOUNT);
        return response;
    }

    public static Response getUser(String email){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParam("email", email)
                .when()
                        .get(Routes.GET_USER_DETAIL);
        return response;
    }
}
