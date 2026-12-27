package com.mahmodyasser.restfulbooker.tests;

import com.mahmodyasser.restfulbooker.base.BaseApiTest;
import com.mahmodyasser.restfulbooker.model.Booking;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.hasItem;

/** TC-RB-11..13: GET /booking list and name filters. */
public class BookingSearchTest extends BaseApiTest {

    @Test(description = "TC-RB-11 The unfiltered list includes a new booking")
    public void listIncludesNewBooking() {
        int id = createBooking(Booking.sample());
        api.search(Map.of()).then().statusCode(200).body("bookingid", hasItem(id));
    }

    @Test(description = "TC-RB-12 Filtering by first and last name returns only that booking")
    public void filterByName() {
        Booking booking = Booking.sample();
        int id = createBooking(booking);
        createBooking(Booking.sample()); // same first name, different last name

        api.search(Map.of("firstname", booking.firstname(), "lastname", booking.lastname()))
                .then().statusCode(200).body("bookingid", contains(id));
    }

    @Test(description = "TC-RB-13 A filter with no match returns an empty list")
    public void filterWithoutMatch() {
        api.search(Map.of("lastname", "NoSuchGuest" + System.nanoTime()))
                .then().statusCode(200).body("$", empty());
    }
}
