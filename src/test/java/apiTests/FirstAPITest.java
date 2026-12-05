package apiTests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.json.JSONObject;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class FirstAPITest {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath = "/api";
    }

//    @Test
//    public void testGetUsers() {
//        Response response = given()
//                .header("Content-Type", "application/json")
//                .when()
//                .get("/users?page=1")
//                .then()
//                .statusCode(200)
//                .body("page", equalTo(1))
//                .body("data", hasSize(greaterThan(0)))
//                .body("data[0].email", containsString("@")).extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//
//    }
//
//    @Test
//    public void testGetUser() {
//        Response response = given()
//                .header("Content-Type", "application/json")
//                .when()
//                .get("/users/2")
//                .then()
//                .statusCode(200)
//                .body("data.id", equalTo(2))
//                .body("data.email", containsString("@"))
//                .extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//    }

//    @Test
//    public void testCreateUser() {
//        JSONObject body = new JSONObject();
//        body.put("name", "Mohammed Taher");
//        body.put("job", "Software Engineer");
//
//        Response response = given()
//                .header("Content-Type", "application/json")
//                .body(body.toString())
//                .when()
//                .post("/users")
//                .then()
//                .statusCode(201)
//                .body("name", equalTo("Mohammed Taher"))
//                .body("job", equalTo("Software Engineer"))
//                .extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//
////        String createdId = response.jsonPath().getString("id");
////        System.out.println("Created user with ID: " + createdId);
////
////        // Chain: use the created ID in the next request
////        given()
////                .pathParam("id", createdId)
////                .when()
////                .get("/users/{id}")
////                .then()
////                .statusCode(200);
//
//    }
//
//    @Test
//    public void testUpdateUser() {
//        String body = "{\"name\":\"Ahmed Updated\",\"job\":\"SDET\"}";
//
//        Response response = given()
//                .contentType("application/json")
//                .body(body)
//                .when()
//                .put("/users/2")
//                .then()
//                .statusCode(200)
//                .body("name", equalTo("Ahmed Updated"))
//                .body("updatedAt", notNullValue()).extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//    }
//
//    @Test
//    public void testPatchUser() {
//        String body = "{\"job\":\"Senior SDET\"}";
//
//        Response response = given()
//                .contentType("application/json")
//                .body(body)
//                .when()
//                .patch("/users/2")
//                .then()
//                .statusCode(200)
//                .body("job", equalTo("Senior SDET"))
//                .body("updatedAt", notNullValue()).extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//    }
//
//    @Test
//    public void testDeleteUser() {
//        Response response = given()
//                .when()
//                .delete("/users/2")
//                .then()
//                .statusCode(204).extract().response();
//
//        System.out.println("Response: " + response.asPrettyString());
//    }


    @Test
    public void getAuthToken() {
        Response response = given()
                .contentType("application/json")
                .body("{\"email\":\"eve.holt@reqres.in\",\"password\":\"cityslicka\"}")
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract().response();
        System.out.println("Response: " + response.asPrettyString());

        // return response.jsonPath().getString("token");
    }

//    @Test
//    public void testAuthToken() {
//        String authToken = getAuthToken();
//
//        given()
//                .header("Authorization", "Bearer " + authToken)
//                .when()
//                .get("protected/resource")
//                .then()
//                .statusCode(200);
//    }


}
