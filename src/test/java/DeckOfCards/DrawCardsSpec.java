package DeckOfCards;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import payload.POJO.DrawCards.DrawCardsPOJO;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.responseSpecification;

public class DrawCardsSpec {

    public static void main(String[] args) {



        // 1. create request specification object

      RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://deckofcardsapi.com/")
                .addQueryParam("count", "2")
                .build();

      // 2. call given method

        RequestSpecification request = given().log().all().spec(requestSpecification);

        // 3. call when method

        Response response = request.when().get("/api/deck/2x5bdbhnt490/draw/");

        // 4. create ResponseSpecification object
        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

        // 5. call the method then
        DrawCardsPOJO drawObj = response.then().log().all().spec(responseSpecification).extract().as(DrawCardsPOJO.class);

        String pngURL = drawObj.getCards().get(0).getImages().getPng();
        System.out.println("pngURL="+pngURL);
        System.out.println(drawObj.getCards().get(1).getCode());

       // RestAssured.baseURI = "https://deckofcardsapi.com/";

       /* DrawCardsPOJO drawObj = given().log().all().queryParam("count", "2")
                .when().get("/api/deck/2x5bdbhnt490/draw/")
                .then().log().all().statusCode(200).extract().as(DrawCardsPOJO.class);

        String pngURL = drawObj.getCards().get(0).getImages().getPng();

        System.out.println("pngURL="+pngURL);


        System.out.println(drawObj.getCards().get(1).getCode());*/


    }
}
