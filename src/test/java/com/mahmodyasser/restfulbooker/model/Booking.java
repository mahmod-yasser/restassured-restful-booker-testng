package com.mahmodyasser.restfulbooker.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/** Booking payload. Null fields are left out of the request body. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Booking(String firstname, String lastname, Integer totalprice,
                      Boolean depositpaid, BookingDates bookingdates,
                      String additionalneeds) {

    /** Valid booking with a unique last name, so searches never match other visitors' data. */
    public static Booking sample() {
        return new Booking("QaDemo", "Guest" + System.nanoTime(), 150, true,
                new BookingDates("2027-01-10", "2027-01-15"), "Breakfast");
    }

    public Booking withPrice(int price) {
        return new Booking(firstname, lastname, price, depositpaid, bookingdates, additionalneeds);
    }

    public Booking withDates(String checkin, String checkout) {
        return new Booking(firstname, lastname, totalprice, depositpaid,
                new BookingDates(checkin, checkout), additionalneeds);
    }

    public Booking withoutAdditionalNeeds() {
        return new Booking(firstname, lastname, totalprice, depositpaid, bookingdates, null);
    }
}
