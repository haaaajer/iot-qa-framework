package com.iot.qa.utils;

import com.iot.qa.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Base API client — centralizes RestAssured configuration.
 * All API step definitions extend or use this class.
 */
public class ApiClient {

    private static RequestSpecification requestSpec;

    public static RequestSpecification getSpec() {
        if (requestSpec == null) {
            ConfigManager config = ConfigManager.getInstance();
            requestSpec = new RequestSpecBuilder()
                .setBaseUri(config.get("api.base.url"))
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
        }
        return requestSpec;
    }

    public static void reset() {
        requestSpec = null;
    }
}
