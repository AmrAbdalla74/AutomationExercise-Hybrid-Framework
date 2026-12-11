package com.automationexercise.api.base;

import com.automationexercise.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

public abstract class BaseApi {

    protected static RequestSpecification getRequestSpec(){
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base_url"))
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
}
