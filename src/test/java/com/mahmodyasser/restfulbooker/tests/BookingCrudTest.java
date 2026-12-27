package com.mahmodyasser.restfulbooker.tests;

import com.mahmodyasser.restfulbooker.base.BaseApiTest;
import com.mahmodyasser.restfulbooker.model.Booking;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

/** TC-RB-05..10: booking lifecycle. Each test creates its own booking. */
public class BookingCrudTest extends BaseApiTest {

    @Test(description = "TC-RB-05 Create returns an id, echoes the booking and matches the schema")
    public void createBooking() {
        Booking booking = Booking.sample();
        Response response = api.create(booking);
        response.then().statusCode(200);
        track(response.path("bookingid"));

        response.then().body(matchesJsonSchemaInClasspath("schemas/created-booking.json"));
        Assert.assertEquals(response.jsonPath().getObject("booking", Booking.class), booking);
    }

    @Test(description = "TC-RB-06 A created booking can be read back unchanged")
    public void readBooking() {
        Booking booking = Booking.sample();
        Assert.assertEquals(fetch(createBooking(booking)), booking);
    }

    @Test(description = "TC-RB-07 additionalneeds is optional")
    public void createWithoutAdditionalNeeds() {
        Booking booking = Booking.sample().withoutAdditionalNeeds();
        Assert.assertEquals(fetch(createBooking(booking)), booking);
    }

    @Test(description = "TC-RB-08 PUT replaces the booking and the change is stored")
    public void updateBooking() {
        int id = createBooking(Booking.sample());
        Booking replacement = Booking.sample().withPrice(999).withDates("2027-02-01", "2027-02-03");

        api.update(id, replacement, token).then().statusCode(200);
        Assert.assertEquals(fetch(id), replacement);
    }

    @Test(description = "TC-RB-09 PATCH changes only the fields that were sent")
    public void patchBooking() {
        Booking original = Booking.sample();
        int id = createBooking(original);

        api.patch(id, Map.of("totalprice", 275), token).then().statusCode(200);
        Assert.assertEquals(fetch(id), original.withPrice(275));
    }

    // The API answers a successful delete with 201 (200 or 204 would be expected).
    @Test(description = "TC-RB-10 DELETE removes the booking")
    public void deleteBooking() {
        int id = createBooking(Booking.sample());

        api.delete(id, token).then().statusCode(201);
        api.get(id).then().statusCode(404);
    }
}
