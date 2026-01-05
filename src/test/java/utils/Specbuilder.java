package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;


public class Specbuilder
{
    public static RequestSpecification getRequestType()
    {
        return new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .setContentType("application/json")
                .build();
    }

    public static ResponseSpecification getResponseSpec()
    {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectBody("id", equalTo(1))
                .expectHeader("Content-Type", containsString("application/json"))
                .build();

    }

}
