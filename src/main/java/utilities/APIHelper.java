package utilities;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;
import static utilities.PropertiesManager.frameworkConfig;

public class APIHelper {

    public static RequestSpecification requestSpec;
    public static ResponseSpecification responseSpec;

    public static void configureRestAssured() {
        // Set the base URI for RestAssured
        RequestSpecBuilder reqBuilder = new RequestSpecBuilder()
                .setBaseUri(frameworkConfig.getProperty("apiBaseUrl"))
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .log(LogDetail.ALL);  // log all requests

        ResponseSpecBuilder resBuilder = new ResponseSpecBuilder()
                .expectResponseTime(lessThan(5000L))
                .log(LogDetail.ALL);

        requestSpec = reqBuilder.build();
        responseSpec = resBuilder.build();


    }
}
