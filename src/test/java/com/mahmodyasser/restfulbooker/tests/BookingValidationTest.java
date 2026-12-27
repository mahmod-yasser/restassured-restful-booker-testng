package com.mahmodyasser.restfulbooker.tests;

import com.mahmodyasser.restfulbooker.base.BaseApiTest;
import com.mahmodyasser.restfulbooker.model.Booking;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.nullValue;

/**
 * TC-RB-24..32: invalid input. Several tests pin down behaviour that differs
 * from what a client would expect; those are listed as findings in the README.
 */
public class BookingValidationTest extends BaseApiTest {

    private static Map<String, Object> validBody() {
        return new HashMap<>(Map.of(
                "firstname", "QaDemo", "lastname", "Guest", "totalprice", 150,
                "depositpaid", true,
                "bookingdates", Map.of("checkin", "2027-01-10", "checkout", "2027-01-15")));
    }

    @DataProvider(name = "requiredFields")
    public Object[][] requiredFields() {
        return new Object[][]{
                {"TC-RB-24", "firstname"}, {"TC-RB-25", "lastname"}, {"TC-RB-26", "totalprice"},
                {"TC-RB-27", "depositpaid"}, {"TC-RB-28", "bookingdates"},
        };
    }

    @Test(dataProvider = "requiredFields",
            description = "TC-RB-24..28 Finding: a missing required field returns 500, not 400")
    public void missingRequiredField(String caseId, String field) {
        Map<String, Object> body = validBody();
        body.remove(field);
        api.create(body).then().statusCode(500);
    }

    @Test(description = "TC-RB-29 Malformed JSON returns 400")
    public void malformedJson() {
        api.create("{\"firstname\":").then().statusCode(400);
    }

    @Test(description = "TC-RB-30 PUT with an incomplete body returns 400 and changes nothing")
    public void incompleteUpdate() {
        Booking original = Booking.sample();
        int id = createBooking(original);

        api.update(id, Map.of("firstname", "Only"), token).then().statusCode(400);
        Assert.assertEquals(fetch(id), original);
    }

    @Test(description = "TC-RB-31 Finding: a non-numeric price is accepted and stored as null")
    public void nonNumericPrice() {
        Map<String, Object> body = validBody();
        body.put("totalprice", "abc");

        Response response = api.create(body);
        response.then().statusCode(200);
        track(response.path("bookingid"));
        response.then().body("booking.totalprice", nullValue());
    }

    @Test(description = "TC-RB-32 Finding: checkout before checkin is accepted")
    public void checkoutBeforeCheckin() {
        Booking reversed = Booking.sample().withDates("2027-01-15", "2027-01-10");
        Assert.assertEquals(fetch(createBooking(reversed)), reversed);
    }
}
