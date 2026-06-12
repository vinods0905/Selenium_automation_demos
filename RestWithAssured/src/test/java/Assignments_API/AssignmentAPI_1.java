package Assignments_API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;

import HttpMethods.PojoData;

public class AssignmentAPI_1 {

	// input data through Hash map
	@Test
	public void postwithHashMap() {
		// Request payload
		HashMap<String, Object> data = new HashMap<String, Object>();
		data.put("name", "Nitin");
		data.put("job", "QA");

		given().contentType("application/json") // type of the data format
				.body(data).when().post("https://reqres.in/api/users")// endpoint
				.then().statusCode(201).body("name", equalTo("Nitin"))// validating the name in the response
				.log().body();

	}

	// input data through POJO Object
	@Test
	public void post_Pojo() {
		// payload
		PojoData data = new PojoData();
		data.setName("Sachin");
		data.setJob("SDET");

		given().contentType("application/json") // type of the data format
				.body(data).when().post("https://reqres.in/api/users")// endpoint
				.then().statusCode(201).body("name", equalTo("Sachin"))// validating the name in the response
				.log() // print
				.body();

	}

	// Delete user
	@Test
	public void deleteRequest() {
		given().when().delete("https://reqres.in/api/users/2").then().statusCode(204).log().all();

	}

	// Multiuser request
	@Test
	public void multiUserRequest() {
		// https://reqres.in/api/users/2
		given().when().get("https://reqres.in/api/users?page=1").then().statusCode(200).log().all();
	}

	@Test
	public void testOauth2Authentication() {
		String apiToken = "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";
		String url = "https://docs.github.com";

		given().auth().oauth2(apiToken).when().get(url).then().statusCode(200).log();
	}

}
