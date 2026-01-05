package tests;

import base.BaseTest;
import utils.Authutil;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class SecureApiTest extends BaseTest{

    @Test
    public void  validatesecureapi()
    {
        String token = Authutil.getToken();

        given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/users/2")
                .then()
                .statusCode(200);


        Authutil.setToken("dummy_token_123");
        given()
                .header("Authorization", "Bearer " + Authutil.getToken())
                .when()
                .get("/api/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .log().all();
    }
}


