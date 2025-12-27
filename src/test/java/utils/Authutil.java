package utils;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Authutil {

    //Basic authentication
    public static RequestSpecification basicAuth(String username, String password)
    {
        return given().auth().preemptive().basic(username,password);
    }

    // Bearer Token
    public static RequestSpecification bearerToken(String token)
    {
        return given().auth().oauth2(token);
    }


}
