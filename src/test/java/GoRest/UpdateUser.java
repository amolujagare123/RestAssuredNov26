package GoRest;

import io.restassured.RestAssured;
import payload.POJO.GORestUpdateResp;

import static io.restassured.RestAssured.given;

public class UpdateUser {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://gorest.co.in/";

        GORestUpdateResp resp = given().log().all()
                //.contentType("application/json")
                .header("Content-Type", "application/json")
                .auth().oauth2("gorest_fTId5gH6j2zDq3ws0nmDAUKTgNWuYTuARYaNknMLHYq4B06Af")
                .body("{\n" +
                        "  \"name\": \"shruti\",\n" +
                        "  \"email\": \"shruti.t123@gmail.com\",\n" +
                        "  \"status\": \"inactive\"\n" +
                        "}")
                .when().patch("/public/v3/users/01a2511b-a189-727f-9c76-c87bb4eaa8a9")
                .then().log().all().statusCode(200).extract().as(GORestUpdateResp.class);

        System.out.println(resp.getUpdated_at());
        System.out.println(resp.getCreated_at());
        System.out.println(resp.getName());
        System.out.println(resp.getEmail());
        System.out.println(resp.getId());
        System.out.println(resp.getStatus());


    }
}
