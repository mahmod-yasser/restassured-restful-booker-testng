package com.mahmodyasser.restfulbooker.client;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * One method per API operation. Methods return the raw response, so tests
 * decide what to assert. Pass a null token to send no credentials.
 */
public class BookingClient {

    public static final String BASE_URL =
            System.getProperty("baseUrl", "https://restful-booker.herokuapp.com");

    private final RequestSpecification spec = new RequestSpecBuilder()
            .setBaseUri(BASE_URL)
            .setContentType(ContentType.JSON)
            // Plain string: ContentType.JSON sends several types, and the API answers 418 to those.
            .setAccept("application/json")
            .build();

    private RequestSpecification request(String token) {
        RequestSpecification request = given().spec(spec);
        return token == null ? request : request.cookie("token", token);
    }

    public Response ping() {
        return request(null).get("/ping");
    }

    public Response authenticate(Map<String, String> credentials) {
        return request(null).body(credentials).post("/auth");
    }

    public Response create(Object body) {
        return request(null).body(body).post("/booking");
    }

    public Response get(int id) {
        return request(null).get("/booking/{id}", id);
    }

    public Response search(Map<String, String> filters) {
        return request(null).queryParams(filters).get("/booking");
    }

    public Response update(int id, Object body, String token) {
        return request(token).body(body).put("/booking/{id}", id);
    }

    public Response patch(int id, Object body, String token) {
        return request(token).body(body).patch("/booking/{id}", id);
    }

    public Response delete(int id, String token) {
        return request(token).delete("/booking/{id}", id);
    }
}
