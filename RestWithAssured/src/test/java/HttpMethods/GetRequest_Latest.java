package HttpMethods;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class GetRequest_Latest {
	/*
	 * given()-pre-requisite
	 * headers/cookie/path/query/requestpayload(resources)/authentication
	 * 
	 * when()-send request GET/POST/PUT/PATCH/DELETE
	 * 
	 * then()-validate the response status code/response/response payload/msg
	 */
	@Test
	public void singleUserRequest() {
		// https://reqres.in/api/users/2
		given().when().get("https://reqres.in/api/users/2").then().statusCode(200)
				.body("data.first_name", equalTo("Janet")).body("data.email", equalTo("janet.weaver@reqres.in")).log()
				.all();// return the complete
		// response from the
		// server
	}

}
