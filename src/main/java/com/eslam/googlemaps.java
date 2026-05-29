package com.eslam;

import com.sun.source.tree.ImportTree;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static io.restassured.RestAssured.given;

public class googlemaps {

    public static void main(String[] args) {
        // given all input details
        // when submit the API here you add the resource and http method
        // then validate the response

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String response = given().log().all().queryParam("key", "qaclick123")
                .body(addplace.addplacepayload()).when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).body("scope" , equalTo("APP"))
                .header("server" , "Apache/2.4.52 (Ubuntu)").extract().response().asString();
        System.out.println(response);

        // If I want to extract the place_id from the response
            String placeid = given().log().all().queryParam("key", "qaclick123")
                    .body(addplace.addplacepayload()).when().post("/maps/api/place/add/json")
                    .then().assertThat().statusCode(200).body("scope" , equalTo("APP"))
                    .header("server" , "Apache/2.4.52 (Ubuntu)").extract().path("place_id");
        System.out.println(placeid);
    }




}
