package tests;

import base.BaseTest;
import utils.Authutil;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

public class SecureApiTest extends BaseTest{

    @Test
    public void  validatesecureapi()
    {
        Authutil.bearerToken("dummy_token_123")
                .when()
                .get("/api/users/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .log().all();

    }
}


