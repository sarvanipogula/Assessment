package com.labcorp.qa.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class BeeceptorApiSteps {
    private static final String GET_ENDPOINT = "https://echo.free.beeceptor.com/sample-request?author=beeceptor";
    private static final String POST_ENDPOINT = "http://echo.free.beeceptor.com/sample-request?author=beeceptor";

    private Response response;

    @When("I send a GET request to the Beeceptor sample endpoint")
    public void sendGetRequest() {
        response = given()
                .accept(ContentType.JSON)
                .header("X-Test-Source", "labcorp-qa-automation")
                .when()
                .get(GET_ENDPOINT)
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Then("the GET response should include path, ip, and headers")
    public void assertGetResponseMetadata() {
        assertThat(response.jsonPath().getString("path")).contains("/sample-request");
        assertThat(response.jsonPath().getString("ip")).isNotBlank();
        Map<String, ?> headers = response.jsonPath().getMap("headers");
        assertThat(headers).isNotEmpty();
        assertThat(headers.keySet().stream().map(String::toLowerCase)).contains("x-test-source");
    }

    @When("I send the sample order payload to the Beeceptor sample endpoint")
    public void sendPostRequest() throws JsonProcessingException {
    	ObjectMapper objectMapper = new ObjectMapper();
    	String payload = objectMapper.writeValueAsString(sampleOrderPayload());
        response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(POST_ENDPOINT)
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Then("the POST response should preserve the submitted customer information")
    public void assertCustomerInformation() {
        String body = response.asString();
        assertThat(body).contains("Jane Smith");
        assertThat(body).contains("janesmith@example.com");
        assertThat(body).contains("1-987-654-3210");
        assertThat(body).contains("456 Oak Street");
        assertThat(body).contains("Metropolis");
    }

    @Then("the POST response should preserve the submitted product information")
    public void assertProductInformation() {
        String body = response.asString();
        assertThat(body).contains("A101");
        assertThat(body).contains("Wireless Headphones");
        assertThat(body).contains("B202");
        assertThat(body).contains("Smartphone Case");
        assertThat(body).contains("79.99");
        assertThat(body).contains("15.99");
    }

    @Then("the POST response should preserve the submitted payment details")
    public void assertPaymentDetails() {
        String body = response.asString();
        assertThat(body).contains("credit_card");
        assertThat(body).contains("txn_67890");
        assertThat(body).contains("111.97");
        assertThat(body).contains("USD");
        assertThat(body).contains("processing");
    }

    private Map<String, Object> sampleOrderPayload() {
        return Map.of(
                "order_id", "12345",
                "customer", Map.of(
                        "name", "Jane Smith",
                        "email", "janesmith@example.com",
                        "phone", "1-987-654-3210",
                        "address", Map.of(
                                "street", "456 Oak Street",
                                "city", "Metropolis",
                                "state", "NY",
                                "zipcode", "10001",
                                "country", "USA"
                        )
                ),
                "items", List.of(
                        Map.of("product_id", "A101", "name", "Wireless Headphones", "quantity", 1, "price", 79.99),
                        Map.of("product_id", "B202", "name", "Smartphone Case", "quantity", 2, "price", 15.99)
                ),
                "payment", Map.of(
                        "method", "credit_card",
                        "transaction_id", "txn_67890",
                        "amount", 111.97,
                        "currency", "USD"
                ),
                "shipping", Map.of(
                        "method", "standard",
                        "cost", 5.99,
                        "estimated_delivery", "2024-11-15"
                ),
                "order_status", "processing",
                "created_at", "2024-11-07T12:00:00Z"
        );
    }
}
