package com.mahmodyasser.restfulbooker.tests;

import com.mahmodyasser.restfulbooker.base.BaseApiTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.nullValue;

/** TC-RB-01..04: POST /auth. */
public class AuthTest extends BaseApiTest {

    @Test(description = "TC-RB-01 Valid credentials return a token")
    public void validCredentialsReturnToken() {
        api.authenticate(Map.of("username", USERNAME, "password", PASSWORD))
                .then().statusCode(200)
                .body("token", matchesPattern("[0-9a-z]+"))
                .body("reason", nullValue());
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"TC-RB-02 wrong password", Map.of("username", USERNAME, "password", "wrong")},
                {"TC-RB-03 unknown user", Map.of("username", "nobody", "password", PASSWORD)},
                {"TC-RB-04 empty body", Map.of()},
        };
    }

    // The API reports a failed login with 200 plus a reason (401 would be expected).
    @Test(dataProvider = "invalidCredentials",
            description = "TC-RB-02..04 Invalid credentials return a reason and no token")
    public void invalidCredentialsReturnNoToken(String caseId, Map<String, String> credentials) {
        api.authenticate(credentials)
                .then().statusCode(200)
                .body("reason", equalTo("Bad credentials"))
                .body("token", nullValue());
    }
}
