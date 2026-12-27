# REST Assured + Java + TestNG — Restful-Booker API

[![Tests](https://github.com/mahmod-yasser/restassured-restful-booker-testng/actions/workflows/tests.yml/badge.svg)](https://github.com/mahmod-yasser/restassured-restful-booker-testng/actions/workflows/tests.yml)

API automation demo against the public practice service
[Restful-Booker](https://restful-booker.herokuapp.com/apidoc/index.html).

## What it covers

**32 test executions** from 19 `@Test` methods. The full list is in
[TEST_CASES.md](TEST_CASES.md).

| Area | Executions | Coverage |
|---|---|---|
| Authentication | 4 | Token for valid credentials; wrong password, unknown user, empty body |
| Booking lifecycle | 6 | Create (with JSON schema check), read, optional field, PUT, PATCH, DELETE |
| Search | 3 | Full list, filter by name, filter with no match |
| Access and unknown ids | 10 | PUT/PATCH/DELETE without a token and with an invalid one; unknown ids |
| Validation | 9 | Missing required fields, malformed JSON, incomplete PUT, invalid price, reversed dates |

## Findings

The tests assert what the API really does. These responses differ from what a
client would normally expect:

| Request | Actual | Expected |
|---|---|---|
| Login with wrong credentials | `200` with a `reason` | `401` |
| Create without a required field | `500` | `400` |
| Create with the price `"abc"` | `200`, price stored as `null` | `400` |
| Create with checkout before checkin | `200`, booking stored | `400` |
| Successful DELETE | `201` | `200` or `204` |
| PUT, PATCH or DELETE on an unknown id | `405` | `404` |

## Design

- `client/BookingClient` has one method per API operation and returns the raw response.
- `model/` holds the request and response bodies as Java records.
- `base/BaseApiTest` gets the token and deletes every booking a test creates.
- Each test creates its own data, so tests do not depend on each other.
- After a rejected request, tests read the booking again to confirm it did not change.

## Run

Needs Java 17 and Maven.

```bash
mvn test
mvn test -DbaseUrl=http://localhost:3001   # a local Restful-Booker instance
```

GitHub Actions runs the suite on every push and pull request. The service is
public and shared, so a failed run can also mean that it was unavailable.

## Tech

Java 17 · REST Assured 5.5 · TestNG 7.10 · Jackson · Maven · GitHub Actions

## About

Practice project by Mahmod Yasser Agamy, Software QA Engineer. Built on a public
demo API; not production work.
