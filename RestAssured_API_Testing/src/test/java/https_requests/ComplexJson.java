package https_requests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import utils.Payloads;

public class ComplexJson {
	static JsonPath js = new JsonPath(Payloads.complexJson());

	public static void main(String[] args) {

		int count = js.getInt("courses.size()");

		System.out.println(count);

		int purchaseAmount = js.getInt("dashboard.purchaseAmount");

		System.out.println(purchaseAmount);

		String firstCourseName = js.getString("courses[0].title");

		System.out.println(firstCourseName);

		// allCoursesWithPrice();

		// copiesSold("Cypress");

		// verifySumOfAllCourses();

	}

	@Test
	public static void verifySumOfAllCourses() {
		int totalAmount = 0;
		
		for (int i = 0; i < js.getInt("courses.size()"); i++) 
		{
			String courseName = js.getString("courses[" + i + "].title");
			int coursePrice = js.getInt("courses[" + i + "].price");
			int copiesSold = js.getInt("courses[" + i + "].copies");

			System.out.println("Total amount of " + courseName + " --" + copiesSold * coursePrice);
			totalAmount = totalAmount + copiesSold * coursePrice;

		}
		
		int actAmountPurchased = js.getInt("dashboard.purchaseAmount");
		Assert.assertEquals(actAmountPurchased, totalAmount,"The amount not matched");
		/*
		 * if (actAmountPurchased == totalAmount) {
		 * System.out.println("Total amount--> " + totalAmount +
		 * " is matching with Purchased Amount-->" + actAmountPurchased); } else {
		 * System.out.println("Total amount--> " + totalAmount +
		 * " is Not matching with Purchased Amount-->"+ actAmountPurchased); }
		 */
	}

	public static void allCoursesWithPrice() {
		
		for (int i = 0; i < js.getInt("courses.size()"); i++) 
		{
			String courseName = js.getString("courses[" + i + "].title");
			int coursePrice = js.getInt("courses[" + i + "].price");

			System.out.println("CourseName--" + courseName + " and its price is-- " + coursePrice);
		}
	}

	public static void copiesSold(String ExpCourseName) {
		
		for (int i = 0; i < js.getInt("courses.size()"); i++) 
		{
			String courseName = js.getString("courses[" + i + "].title");

			if (courseName.equalsIgnoreCase(ExpCourseName)) 
			{
				int copiesSold = js.getInt("courses[" + i + "].copies");
				System.out.println("Copies sold of " + courseName + " is -- " + copiesSold);
				break;
			}
		}
	}
}
