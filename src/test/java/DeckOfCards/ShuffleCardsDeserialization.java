package DeckOfCards;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import payload.POJO.DeckResponse;

import static io.restassured.RestAssured.given;

public class ShuffleCardsDeserialization {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://deckofcardsapi.com/";

        DeckResponse respObj = given().log().all().queryParam("deck_count", "1")
                .when().get("/api/deck/new/shuffle")
                .then().log().all().statusCode(200).extract().as(DeckResponse.class);

        boolean shuffled = respObj.getShuffled();
        boolean success = respObj.getSuccess();
        String deckID = respObj.getDeck_id();
        int remaining = respObj.getRemaining();

        System.out.println("success="+success);
        System.out.println("deckID="+deckID);
        System.out.println("remaining="+remaining);
        System.out.println("shuffled="+shuffled);




    }

}
