package com.automationexercise.api;

import com.automationexercise.api.endpoints.BrandsEndpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrandsApiTest {

    @Test(
            testName = "API 3: GET All Brands List",
            description = "Verify that GET returns all brands successfully"
    )
    public void shouldReturnAllBrands(){
        Response response = BrandsEndpoints.getAllBrands();
        Assert.assertEquals(response.getStatusCode(),200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200, "Unexpected responseCode");
        Assert.assertFalse(response.jsonPath().getList("brands").isEmpty(), "Brands list should not be empty");
    }

    @Test(
            testName = "API 4: PUT To All Brands List",
            description = "Verify that PUT is rejected with responseCode 405"
    )
    public void shouldRejectPutToBrandsList(){
        Response response = BrandsEndpoints.putToBrandsList();
        Assert.assertEquals(response.getStatusCode(), 200, "Unexpected HTTP status code");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405, "Unexpected responseCode");
        Assert.assertEquals(response.jsonPath().getString("message"), "This request method is not supported.", "Unexpected error message");
    }
}
