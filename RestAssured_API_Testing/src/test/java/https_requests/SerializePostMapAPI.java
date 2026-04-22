package https_requests;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import io.restassured.response.Response;
import pojoClasses.Location;
import pojoClasses.PostMapPOJO;

public class SerializePostMapAPI {
	
	public static void main(String[] args) {
		PostMapPOJO postMap = new PostMapPOJO();
		postMap.setAccuracy(50);
		postMap.setAddress("29, side layout, cohen 09");
		postMap.setLanguage("telugu");
		postMap.setName("Nagarjuna");
		postMap.setPhone_number("8431545434");
		postMap.setWebsite("http://google.com");
		List<String> types = new ArrayList<String>();
		types.add("shop");
		types.add("show park");
		postMap.setTypes(types);
		Location l=new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		postMap.setLocation(l);

		Response response = given().baseUri("https://rahulshettyacademy.com").queryParam("key", "qaclick123").body(postMap).
		when().log().all().post("/maps/api/place/add/json");
		
		System.out.println(response.statusCode());
	}
	
}
