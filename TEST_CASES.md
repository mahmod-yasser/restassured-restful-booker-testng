# Test cases — Restful-Booker API

| ID | Request | Scenario | Expected by the test |
|---|---|---|---|
| TC-RB-01 | POST /auth | Valid credentials | 200, token |
| TC-RB-02 | POST /auth | Wrong password | 200, "Bad credentials", no token |
| TC-RB-03 | POST /auth | Unknown user | 200, "Bad credentials", no token |
| TC-RB-04 | POST /auth | Empty body | 200, "Bad credentials", no token |
| TC-RB-05 | POST /booking | Valid booking | 200, id, same data, schema matches |
| TC-RB-06 | GET /booking/{id} | Read a new booking | 200, same data |
| TC-RB-07 | POST /booking | No additionalneeds | 200, stored without it |
| TC-RB-08 | PUT /booking/{id} | Replace all fields | 200, new data stored |
| TC-RB-09 | PATCH /booking/{id} | Change the price only | 200, other fields unchanged |
| TC-RB-10 | DELETE /booking/{id} | Delete a booking | 201, then GET returns 404 |
| TC-RB-11 | GET /booking | No filter | 200, includes the new booking |
| TC-RB-12 | GET /booking | Filter by first and last name | 200, only that booking |
| TC-RB-13 | GET /booking | Filter with no match | 200, empty list |
| TC-RB-14 | PUT /booking/{id} | No token | 403, unchanged |
| TC-RB-15 | PATCH /booking/{id} | No token | 403, unchanged |
| TC-RB-16 | DELETE /booking/{id} | No token | 403, unchanged |
| TC-RB-17 | PUT /booking/{id} | Invalid token | 403, unchanged |
| TC-RB-18 | PATCH /booking/{id} | Invalid token | 403, unchanged |
| TC-RB-19 | DELETE /booking/{id} | Invalid token | 403, unchanged |
| TC-RB-20 | GET /booking/{id} | Unknown id | 404 |
| TC-RB-21 | PUT /booking/{id} | Unknown id | 405 |
| TC-RB-22 | PATCH /booking/{id} | Unknown id | 405 |
| TC-RB-23 | DELETE /booking/{id} | Unknown id | 405 |
| TC-RB-24 | POST /booking | No firstname | 500 (finding) |
| TC-RB-25 | POST /booking | No lastname | 500 (finding) |
| TC-RB-26 | POST /booking | No totalprice | 500 (finding) |
| TC-RB-27 | POST /booking | No depositpaid | 500 (finding) |
| TC-RB-28 | POST /booking | No bookingdates | 500 (finding) |
| TC-RB-29 | POST /booking | Malformed JSON | 400 |
| TC-RB-30 | PUT /booking/{id} | Incomplete body | 400, unchanged |
| TC-RB-31 | POST /booking | Price "abc" | 200, price is null (finding) |
| TC-RB-32 | POST /booking | Checkout before checkin | 200, stored (finding) |
