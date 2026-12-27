package com.mahmodyasser.restfulbooker.base;

import com.mahmodyasser.restfulbooker.client.BookingClient;
import com.mahmodyasser.restfulbooker.model.Booking;
import io.restassured.RestAssured;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Shared client, admin token, and cleanup of every booking a test creates. */
public abstract class BaseApiTest {

    /** Public credentials published in the Restful-Booker documentation. */
    protected static final String USERNAME = "admin";
    protected static final String PASSWORD = "password123";

    /** Far above any id the demo reaches between its regular data resets. */
    protected static final int UNKNOWN_ID = 99_999_999;

    protected final BookingClient api = new BookingClient();
    protected String token;

    private final List<Integer> createdIds = new ArrayList<>();

    @BeforeClass(alwaysRun = true)
    public void logIn() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        api.ping().then().statusCode(201); // health check answers 201, not 200
        token = api.authenticate(Map.of("username", USERNAME, "password", PASSWORD))
                .then().statusCode(200).extract().path("token");
    }

    @AfterMethod(alwaysRun = true)
    public void deleteCreatedBookings() {
        // No assertion: a test may already have deleted its own booking.
        createdIds.forEach(id -> api.delete(id, token));
        createdIds.clear();
    }

    /** Creates a booking, registers it for cleanup and returns its id. */
    protected int createBooking(Booking booking) {
        int id = api.create(booking).then().statusCode(200).extract().path("bookingid");
        return track(id);
    }

    protected int track(int id) {
        createdIds.add(id);
        return id;
    }

    protected Booking fetch(int id) {
        return api.get(id).then().statusCode(200).extract().as(Booking.class);
    }
}
