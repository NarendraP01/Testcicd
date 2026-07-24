package BasicsTest;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.io.File;

public class Basics {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response = given().queryParam("key", "qaclick1273").header("Content-Type","application/json")
		.body(Files.Payload()).when().post("maps/api/place/add/json").then().extract().response().asString();
		
			System.out.println(response);
	}

}
