package com.automationexercise.api.endpoints;

import com.automationexercise.api.Routes;
import com.automationexercise.api.base.BaseApi;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BrandsEndpoints extends BaseApi {

    public static Response getAllBrands(){
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .get(Routes.BRANDS_LIST);
        return response;
    }

    public static Response putToBrandsList(){
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .put(Routes.BRANDS_LIST);
        return response;
    }
}
