package com.automationexercise.api.endpoints;

import com.automationexercise.api.Routes;
import com.automationexercise.api.base.BaseApi;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ProductsEndpoints extends BaseApi {

    public static Response getAllProducts(){
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .get(Routes.PRODUCTS_LIST);
        return response;
    }

    public static Response postToProductsList(){
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .post(Routes.PRODUCTS_LIST);
        return response;
    }

    public static Response searchProduct(String productName){
        Response response =
                given()
                        .spec(getRequestSpec())
                        .formParam("search_product", productName)
                .when()
                        .post(Routes.SEARCH_PRODUCT);
        return response;
    }

    public static Response searchProductWithoutParameter() {
        Response response =
                given()
                        .spec(getRequestSpec())
                .when()
                        .post(Routes.SEARCH_PRODUCT);
        return response;
    }
}
