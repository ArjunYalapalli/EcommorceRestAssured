package https_requests;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojoClasses.LoginData;
import pojoClasses.LoginResponse;
import pojoClasses.Orders;
import pojoClasses.PlaceOrder;

public class EcommorceAPI {

	public static void main(String[] args) {

		RequestSpecification logInBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		// POST--LogIn Test 
		LoginData login = new LoginData();
		login.setUserEmail("arjunyalapalli44@gmail.com");
		login.setUserPassword("Arjun@123");

		LoginResponse response = given().log().all().spec(logInBase).body(login).when().log().all()
				.post("/api/ecom/auth/login").then().log().all().extract().response().as(LoginResponse.class);

		String token = response.getToken();
		String userID = response.getUserId();

		System.out.println(token);

		// POST--Create Product by passing userID from above step and extracting productID from response for further use in place order and delete product
		RequestSpecification createProductBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).build();

		RequestSpecification createProductGiven = given().spec(createProductBase).param("productName", "HTTP Codes")
				.param("productAddedBy", userID).param("productCategory", "API")
				.param("productSubCategory", "Status codes").param("productPrice", "100")
				.param("productDescription", "API request status codes").param("productFor", "API Testing")
				.multiPart("productImage", new File("C:\\Users\\Dell\\OneDrive\\Documents\\Desktop\\hoodie.jpg"));

		String createProductResponse = createProductGiven.when().post("/api/ecom/product/add-product").then().extract()
				.response().asString();
		JsonPath jsonData = new JsonPath(createProductResponse);
		String productID = jsonData.get("productId");
		System.out.println(productID);

		// POST--Place Order by passing productID from above step

		RequestSpecification addOrderBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).setContentType(ContentType.JSON).build();
		// Create Order object and set the productID
		Orders order1 = new Orders();
		order1.setCountry("India");
		order1.setProductOrderedId(productID);

		// Add to List of Orders
		List<Orders> orderList = new ArrayList<>();
		orderList.add(order1);

		// Set into PlaceOrder object
		PlaceOrder placeOrder = new PlaceOrder();
		placeOrder.setOrders(orderList);

		String responsePlaceorder = given().log().all().spec(addOrderBase).body(placeOrder).when().log().all()
				.post("/api/ecom/order/create-order").then().log().all().extract().response().asString();
		JsonPath jsonDataPlaceOrder = new JsonPath(responsePlaceorder);
		String orderID = jsonDataPlaceOrder.get("orders[0]");
		System.out.println(orderID);

		// GET--Get Order Details by passing orderID from above step and extracting productOrderedId to use in delete product step
		RequestSpecification getOrderDetailsBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).setContentType(ContentType.JSON).addQueryParam("id", orderID)
				.build();

		String getOrderResponse = given().spec(getOrderDetailsBase).when().get("/api/ecom/order/get-orders-details")
				.then().log().body().extract().response().asString();

		JsonPath getOrderJsonResponse = new JsonPath(getOrderResponse);
		String orderedProductID = getOrderJsonResponse.get("data.productOrderedId");
		System.out.println(orderedProductID);

		// DELETE--Delete product by passing productID from above step
		RequestSpecification deleteProductBase = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).setContentType(ContentType.JSON).build();

		String deleteProductResponse = given().spec(deleteProductBase).pathParam("productID", productID).when().log()
				.all().delete("/api/ecom/product/delete-product/{productID}").then().log().all().extract().response()
				.asString();
		String deleteMsg = new JsonPath(deleteProductResponse).get("message");
		System.out.println(deleteMsg);

	}
}
