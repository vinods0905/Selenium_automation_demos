package HttpMethods;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class QueryParameter {

	// https://reqres.in/api/users?page=2
	@Test
	public void queryPathParameter() {
		given().pathParam("path", "users").queryParam("page", 2)

				.when().get("https://reqres.in/api/{path}").then().statusCode(200).log().all();
	}
}
