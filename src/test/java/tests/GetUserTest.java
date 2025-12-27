package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserTest extends base.BaseTest{

    @Test
    public void validateresponse()
    {
        given()
                .when()
                    .get("/users/1")
                .then()

                //status code validation
                    .statusCode(200)

                //header validation
                    .header("Content-Type", containsString("application/json"))

                //json body validation
                    .body("id", equalTo(1))
                .body("data.first_name", equalTo("Jannet"))
                .body("data.email", containsString("@reqres.in"))

                //logging
                .log().all();

    }
}

