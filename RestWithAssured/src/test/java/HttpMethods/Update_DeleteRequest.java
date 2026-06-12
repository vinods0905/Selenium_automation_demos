package HttpMethods;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Update_DeleteRequest {
	@Test
	public void PutRequest() {

		PojoData data = new PojoData();
		data.setName("Abhishek");
		data.setJob("Automation QA");
		// here we are sending the string content and its converting to applicaion/json

		given().contentType("application/json").body(data).when().put("https://reqres.in/api/users/2").then()
				.statusCode(200).log().all();
	}

	@Test
	public void patchRequest() {
		PojoData data = new PojoData();
		data.setJob("Windows QA");
		// data.setJob("Automation QA");
		given().contentType("application/json").body(data).when().patch("https://reqres.in/api/users/2").then()
				.statusCode(200).log().all();

	}

	@Test
	public void deleteRequest() {
		given().when().delete("https://reqres.in/api/users/2").then().statusCode(204).log().all();

	}
}