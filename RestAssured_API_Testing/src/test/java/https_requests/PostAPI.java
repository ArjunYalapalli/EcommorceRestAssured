package https_requests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import utils.Payloads;

public class PostAPI {

	public static void main(String[] args) throws IOException {

		RestAssured.baseURI = "https://rahulshettyacademy.com/";

		// POST 
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body(Payloads.postPlace()/*new String(Files.readAllBytes(Path.of("C:\\Users\\Dell\\OneDrive\\Documents\\Desktop\\New Text Document.txt")))*/)
				.when().post("maps/api/place/add/json")
				.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println(response);
		
		JsonPath jp = new JsonPath(response);
		
		String placeID = jp.getString("place_id");
		String expAddress = "70 Summer walk, India";
		
		// PUT
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body("{\r\n" + 
						"\"place_id\":\""+placeID+"\",\r\n" + 
						"\"address\":\""+expAddress+"\",\r\n" + 
						"\"key\":\"qaclick123\"\r\n" + 
						"}").
				when().put("maps/api/place/update/json")
				.then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));

		
		
			System.out.println(response);

			
		// GET
		String responseGet = given().log().all().queryParam("place_id", placeID).queryParam("key", "qaclick123").when().get("maps/api/place/get/json").then().log().all()
		.assertThat().statusCode(200).extract().response().asString();
		

		//JsonPath jp2 = new JsonPath(responseGet);
		String actualAddress = new JsonPath(responseGet).getString("address");
		System.out.println(actualAddress);
		
		// Assertions
		Assert.assertEquals(expAddress, actualAddress);
	}

}
