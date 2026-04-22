package utils;

import io.restassured.path.json.JsonPath;

public class CommonUtils {

	public static JsonPath jsonPath(String response) {
		JsonPath js = new JsonPath(response);

		return js;

	}
}
