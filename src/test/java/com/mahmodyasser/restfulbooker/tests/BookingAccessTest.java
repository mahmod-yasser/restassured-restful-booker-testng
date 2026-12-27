package com.mahmodyasser.restfulbooker.tests;

import com.mahmodyasser.restfulbooker.base.BaseApiTest;
import com.mahmodyasser.restfulbooker.model.Booking;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

/** TC-RB-14..23: protected operations without valid credentials, and unknown ids. */
public class BookingAccessTest extends BaseApiTest {

    private Response send(String method, int id, String withToken) {
        return switch (method) {
            case "PUT" -> api.update(id, Booking.sample(), withToken);
            case "PATCH" -> api.patch(id, Map.of("totalprice", 1), withToken);
            case "DELETE" -> api.delete(id, withToken);
            default -> throw new IllegalArgumentException(method);
        };
    }

    @DataProvider(name = "unauthorised")
    public Object[][] unauthorised() {
        return new Object[][]{
                {"TC-RB-14", "PUT", null},
                {"TC-RB-15", "PATCH", null},
                {"TC-RB-16", "DELETE", null},
                {"TC-RB-17", "PUT", "not-a-real-token"},
                {"TC-RB-18", "PATCH", "not-a-real-token"},
                {"TC-RB-19", "DELETE", "not-a-real-token"},
        };
    }

    @Test(dataProvider = "unauthorised",
            description = "TC-RB-14..19 A missing or invalid token is rejected and changes nothing")
    public void unauthorisedChangeIsRejected(String caseId, String method, String badToken) {
        Booking original = Booking.sample();
        int id = createBooking(original);

        send(method, id, badToken).then().statusCode(403);
        Assert.assertEquals(fetch(id), original, caseId + " booking must be unchanged");
    }

    @Test(description = "TC-RB-20 Reading an unknown booking returns 404")
    public void readUnknownBooking() {
        api.get(UNKNOWN_ID).then().statusCode(404);
    }

    @DataProvider(name = "changes")
    public Object[][] changes() {
        return new Object[][]{{"TC-RB-21", "PUT"}, {"TC-RB-22", "PATCH"}, {"TC-RB-23", "DELETE"}};
    }

    // The API answers 405 here, although GET on the same id answers 404.
    @Test(dataProvider = "changes",
            description = "TC-RB-21..23 Changing an unknown booking returns 405")
    public void changeUnknownBooking(String caseId, String method) {
        send(method, UNKNOWN_ID, token).then().statusCode(405);
    }
}
