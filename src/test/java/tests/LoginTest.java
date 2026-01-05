package tests;
import utils.Authutil;
import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginTest extends BaseTest {



    @Test


    public void loginAndExtractToken() {

        String loginPayload = "{\n" +
                "  \"email\": \"eve.holt@reqres.in\",\n" +
                "  \"password\": \"cityslicka\"\n" +
                "}";

        Response response =
                given()
                        .spec(requestSpec)
                        .body(loginPayload)
                        .when()
                        .post("/api/login")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        String token = response.jsonPath().getString("token");

        Authutil.setToken(token);

        System.out.println("Token extracted: " + token);

    }
}
