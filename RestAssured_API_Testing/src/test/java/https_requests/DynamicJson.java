package https_requests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.*;

import io.restassured.RestAssured;
import utils.CommonUtils;
import utils.Payloads;

public class DynamicJson {
	
	@Test(dataProvider="BooksData")
	public void addBook(String isbn, String aisle) {
		RestAssured.baseURI = "http://216.10.245.166";
		
		String response = given().header("Content-Type","application/json").body(Payloads.addBook(isbn,aisle))
							.when().log().all().post("Library/Addbook.php")
							.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		String id = CommonUtils.jsonPath(response).get("ID");
		System.out.println(id);
	}
	
	@Test
	public void deleteBook() {
		RestAssured.baseURI = "http://216.10.245.166";
		
		String response = given().header("Content-Type","application/json").body("{\r\n"
				+ " \r\n"
				+ "\"ID\" : \"Rama998\"\r\n"
				+ " \r\n"
				+ "} \r\n"
				+ "")
						.when().log().all().post("Library/DeleteBook.php")
						.then().log().all().assertThat().statusCode(200).extract().response().asString();
		String msg = CommonUtils.jsonPath(response).get("msg");
		Assert.assertEquals(msg, "book is successfully deleted");
	}
	
	
	
	@DataProvider(name = "BooksData")
	public Object[][] getData(){
		return new Object[][] {{"Rama","998"},{"hanuman","987"},{"Lakshman","567"}};
	}
}
