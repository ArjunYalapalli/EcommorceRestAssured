package https_requests;

import static io.restassured.RestAssured.given;

import java.util.List;

import io.restassured.path.json.JsonPath;
import pojoClasses.GetCourse;
import pojoClasses.WebAutomation;

public class OAuthTest {

	public static void main(String[] args) {
		String response = given()
				.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParams("grant_type", "client_credentials")
				.formParams("scope", "trust").when().log().all()
				.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();

		System.out.println(response);

		JsonPath js = new JsonPath(response);

		String accessToken = js.getString("access_token");
		System.out.println(accessToken);

		GetCourse responce2 = given().queryParam("access_token", accessToken).when().log().all()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);

		List<WebAutomation> webAutomationCourses = responce2.getCourses().getWebAutomation();

		for (WebAutomation course : webAutomationCourses) {
			
			String actualCourse = course.getCourseTitle().toString();
			if(actualCourse.equalsIgnoreCase("Cypress")) {
				System.out.println(course.getPrice());
			}

		}
	}
}
