package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.Authutil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetUserTest extends BaseTest {

    @Test
    public void validateResponse() {

        String token = Authutil.getToken();

        given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/users/2")
                .then()
                .statusCode(200)
                // header validation
                .header("Content-Type", containsString("application/json"))
                // body validation
                .body("data.id", equalTo(2))
                .body("data.first_name", equalTo("Janet"))
                .body("data.email", containsString("@reqres.in"));
    }
}
