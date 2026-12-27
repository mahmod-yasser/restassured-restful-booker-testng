package com.mahmodyasser.restfulbooker.model;

/** Stay dates in ISO format (yyyy-MM-dd), as the API sends and expects them. */
public record BookingDates(String checkin, String checkout) {
}
