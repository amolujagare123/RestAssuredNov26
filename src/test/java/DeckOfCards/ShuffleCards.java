package DeckOfCards;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class ShuffleCards {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://deckofcardsapi.com/";

        String respStr = given().log().all().queryParam("deck_count", "1")
                .when().get("/api/deck/new/shuffle")
                .then().log().all().statusCode(200).extract().asString();

        JsonPath jsonPath = new JsonPath(respStr);

        boolean success = jsonPath.get("success");
        String deckID = jsonPath.get("deck_id");
        int remaining = jsonPath.get("remaining");
        boolean shuffled = jsonPath.get("shuffled");


        System.out.println("success="+success);
        System.out.println("deckID="+deckID);
        System.out.println("remaining="+remaining);
        System.out.println("shuffled="+shuffled);



    }

}
