package com.automationexercise.api;

import com.automationexercise.api.endpoints.ProductsEndpoints;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsApiTest {

    @Test(description = "API 1: Get All Products List")
    @Description("Verify that GET returns responseCode 200 and a non-empty products list.")
    public void shouldReturnAllProducts(){

        Response response = ProductsEndpoints.getAllProducts();
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");
        Assert.assertFalse(response.jsonPath().getList("products").isEmpty(), "Products list should not be empty");
    }

    @Test(description = "API 3: GET All Brands List")
    @Description("Verify that GET returns all brands successfully.")
    public void shouldRejectPostToProductsList(){
        Response response = ProductsEndpoints.postToProductsList();
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405, "Unexpected responseCode");
        Assert.assertEquals(response.jsonPath().getString("message"),
                "This request method is not supported.", "Unexpected error message");
    }

    @Test(description = "API 5: POST To Search Product")
    @Description("Verify that POST returns searched products successfully.")
    public void shouldSearchProductSuccessfully(){
            Response response = ProductsEndpoints.searchProduct("top");
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");
        Assert.assertFalse(response.jsonPath().getList("products").isEmpty(), "Search results should not be empty");
    }

    @Test(description = "API 6: POST To Search Product Without Parameter")
    @Description("Verify that POST is rejected with responseCode 400 when search_product is missing.")
    public void shouldRejectSearchWithoutParameter(){
        Response response = ProductsEndpoints.searchProductWithoutParameter();
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400, "Unexpected responseCode");
        Assert.assertEquals(response.jsonPath().getString("message"),
                "Bad request, search_product parameter is missing in POST request.",
                "Unexpected error message");
    }
}
