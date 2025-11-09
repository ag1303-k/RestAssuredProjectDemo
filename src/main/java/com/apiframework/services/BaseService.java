package com.apiframework.services;

import com.apiframework.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * BaseService - Parent class for all API services
 * Contains common REST Assured configurations and methods
 * All service classes will extend this to reuse common functionality
 */
public class BaseService {
    protected static final Logger logger = LogManager.getLogger(BaseService.class);
    protected static RequestSpecification requestSpec;
    protected static ResponseSpecification responseSpec;

    /**
     * Initialize Request and Response Specifications
     * This is called once before all tests
     */
    public static void init() {
        // Set Base URI
        RestAssured.baseURI = ConfigReader.getBaseUrl();
        logger.info("Base URL set to: " + RestAssured.baseURI);

        // Request Specification - Common for all requests
        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())  // Logs request details
                .addFilter(new ResponseLoggingFilter()) // Logs response details
                .build();

        // Response Specification - Common validations for all responses
        responseSpec = new ResponseSpecBuilder()
                .build();

        logger.info("BaseService initialized successfully");
    }

    /**
     * GET Request
     */
    protected Response getRequest(String endpoint) {
        logger.info("========== GET REQUEST ==========");
        logger.info("Endpoint: " + endpoint);
        System.out.println("\n========== GET REQUEST ==========");
        System.out.println("Endpoint: " + endpoint);

        Response response = RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(endpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * GET Request with Path Parameter
     */
    protected Response getRequest(String endpoint, String pathParam) {
        String fullEndpoint = endpoint + "/" + pathParam;
        logger.info("========== GET REQUEST ==========");
        logger.info("Endpoint: " + fullEndpoint);
        System.out.println("\n========== GET REQUEST ==========");
        System.out.println("Endpoint: " + fullEndpoint);

        Response response = RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(fullEndpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * POST Request
     */
    protected Response postRequest(String endpoint, Object body) {
        logger.info("========== POST REQUEST ==========");
        logger.info("Endpoint: " + endpoint);
        System.out.println("\n========== POST REQUEST ==========");
        System.out.println("Endpoint: " + endpoint);
        System.out.println("Request Body:");
        System.out.println(body.toString());

        Response response = RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post(endpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * PUT Request
     */
    protected Response putRequest(String endpoint, String pathParam, Object body) {
        String fullEndpoint = endpoint + "/" + pathParam;
        logger.info("========== PUT REQUEST ==========");
        logger.info("Endpoint: " + fullEndpoint);
        System.out.println("\n========== PUT REQUEST ==========");
        System.out.println("Endpoint: " + fullEndpoint);
        System.out.println("Request Body:");
        System.out.println(body.toString());

        Response response = RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put(fullEndpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * PATCH Request
     */
    protected Response patchRequest(String endpoint, String pathParam, Object body) {
        String fullEndpoint = endpoint + "/" + pathParam;
        logger.info("========== PATCH REQUEST ==========");
        logger.info("Endpoint: " + fullEndpoint);
        System.out.println("\n========== PATCH REQUEST ==========");
        System.out.println("Endpoint: " + fullEndpoint);
        System.out.println("Request Body:");
        System.out.println(body.toString());

        Response response = RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch(fullEndpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * DELETE Request
     */
    protected Response deleteRequest(String endpoint, String pathParam) {
        String fullEndpoint = endpoint + "/" + pathParam;
        logger.info("========== DELETE REQUEST ==========");
        logger.info("Endpoint: " + fullEndpoint);
        System.out.println("\n========== DELETE REQUEST ==========");
        System.out.println("Endpoint: " + fullEndpoint);

        Response response = RestAssured.given()
                .spec(requestSpec)
                .when()
                .delete(fullEndpoint);

        logger.info("Response Status Code: " + response.getStatusCode());
        System.out.println("\n========== RESPONSE ==========");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().prettyPrint());
        System.out.println("==================================\n");

        return response;
    }

    /**
     * Validate Status Code
     */
    protected void validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        if (actualStatusCode == expectedStatusCode) {
            logger.info("Status code validation passed. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        } else {
            logger.error("Status code validation failed. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        }
    }
}

