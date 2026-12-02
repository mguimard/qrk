package com.docdoku.quarkus.tp;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class GreetingResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/hello")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus live coding!"));
    }

    @Test
    void testHelloNameEndpoint() {
        given()
          .when().get("/hello/alice")
          .then()
             .statusCode(200)
             .body(is("Hello alice!"));
    }
}