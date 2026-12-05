package GoRest;

import io.restassured.RestAssured;
import payload.POJO.GoRest;

import static io.restassured.RestAssured.given;

public class CreateUSerPOJO {

    public static void main(String[] args) {
        RestAssured.baseURI = "https://gorest.co.in/";

        GoRest ob = new GoRest();
        ob.setName("anjali");
        ob.setEmail("anjali@gmail.com");
        ob.setStatus("active");

        given().log().all()
                .header("Content-Type","application/json")
                .body(ob)

                .auth().oauth2("gorest_fTId5gH6j2zDq3ws0nmDAUKTgNWuYTuARYaNknMLHYq4B06Af")
                .when().post("/public/v3/users")
                .then().log().all().statusCode(201);
    }
}
