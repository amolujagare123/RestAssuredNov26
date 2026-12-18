package DeckOfCards;

import io.restassured.RestAssured;
import payload.POJO.DrawCards.DrawCardsPOJO;

import static io.restassured.RestAssured.given;

public class DrawCards {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com/";

        DrawCardsPOJO drawObj = given().log().all().queryParam("count", "2")
                .when().get("/api/deck/2x5bdbhnt490/draw/")
                .then().log().all().statusCode(200).extract().as(DrawCardsPOJO.class);

        String pngURL = drawObj.getCards().get(0).getImages().getPng();

        System.out.println("pngURL="+pngURL);


        System.out.println(drawObj.getCards().get(1).getCode());


    }
}
