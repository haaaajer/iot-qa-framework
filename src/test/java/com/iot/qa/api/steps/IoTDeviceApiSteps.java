package com.iot.qa.api.steps;

import com.iot.qa.utils.ApiClient;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

/**
 * Step definitions for IoT Device Management API tests.
 * Uses RestAssured + Cucumber/Gherkin.
 */
public class IoTDeviceApiSteps {

    private Response response;
    private String requestBody;

    @Before
    public void setup() {
        ApiClient.reset();
    }

    // ── Given ──────────────────────────────────────────────────

    @Given("the IoT API is available")
    public void theIoTApiIsAvailable() {
        Response healthCheck = given()
            .spec(ApiClient.getSpec())
            .when()
            .get("/users?page=1");
        Assert.assertEquals(healthCheck.getStatusCode(), 200,
            "❌ API is not available. Status: " + healthCheck.getStatusCode());
        System.out.println("✅ IoT API is available.");
    }

    // ── When ───────────────────────────────────────────────────

    @When("I send a GET request to {string}")
    public void iSendGetRequest(String endpoint) {
        response = given()
            .spec(ApiClient.getSpec())
            .when()
            .get(endpoint);
    }

    @When("I send a POST request to {string} with body:")
    public void iSendPostRequest(String endpoint, String body) {
        response = given()
            .spec(ApiClient.getSpec())
            .body(body)
            .when()
            .post(endpoint);
    }

    @When("I send a PUT request to {string} with body:")
    public void iSendPutRequest(String endpoint, String body) {
        response = given()
            .spec(ApiClient.getSpec())
            .body(body)
            .when()
            .put(endpoint);
    }

    @When("I send a DELETE request to {string}")
    public void iSendDeleteRequest(String endpoint) {
        response = given()
            .spec(ApiClient.getSpec())
            .when()
            .delete(endpoint);
    }

    // ── Then ───────────────────────────────────────────────────

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedCode) {
        Assert.assertEquals(response.getStatusCode(), expectedCode,
            "❌ Expected status " + expectedCode + " but got " + response.getStatusCode());
        System.out.println("✅ Status code: " + expectedCode);
    }

    @Then("the response should contain a list of devices")
    public void theResponseShouldContainAListOfDevices() {
        int size = response.jsonPath().getList("data").size();
        Assert.assertTrue(size > 0, "❌ Device list is empty.");
        System.out.println("✅ Found " + size + " devices.");
    }

    @Then("each device should have an {string}, {string} and {string}")
    public void eachDeviceShouldHaveFields(String f1, String f2, String f3) {
        response.jsonPath().getList("data").forEach(device -> {
            java.util.Map<?, ?> d = (java.util.Map<?, ?>) device;
            Assert.assertNotNull(d.get(f1), "❌ Missing field: " + f1);
            Assert.assertNotNull(d.get(f2), "❌ Missing field: " + f2);
            Assert.assertNotNull(d.get(f3), "❌ Missing field: " + f3);
        });
        System.out.println("✅ All devices have required fields.");
    }

    @Then("the response body should contain {string}")
    public void theResponseBodyShouldContain(String expectedText) {
        Assert.assertTrue(response.getBody().asString().contains(expectedText),
            "❌ Response does not contain: " + expectedText);
        System.out.println("✅ Response contains: " + expectedText);
    }

    @Then("the response should contain field {string}")
    public void theResponseShouldContainField(String field) {
        Assert.assertNotNull(response.jsonPath().get(field),
            "❌ Field not found in response: " + field);
        System.out.println("✅ Field present: " + field);
    }
}
