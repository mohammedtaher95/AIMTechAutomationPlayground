package apiTests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utilities.APIHelper;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static utilities.APIHelper.requestSpec;
import static utilities.APIHelper.responseSpec;

public class APIConfigured {

    @BeforeClass
    public void setUp() {
        APIHelper.configureRestAssured();
    }

    @Test
    public void testGetUserList() {
        given(requestSpec)
                .when()
                .get("/users")
                .then().spec(responseSpec)
                .statusCode(200)
                .body("data", hasSize(greaterThan(0)));
    }

}
