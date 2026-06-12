package HttpMethods;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;

public class PostRequest {
	// https://reqres.in/api/users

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

	@Test
	public void post_Pojo() {
		// payload
		PojoData data = new PojoData();
		data.setName("Sachin");
		data.setJob("SDET");
		// over hearing iam telling api that consider the above data as applicaion/json
		// format
		// we are sending the data as string "sachin" and its converting to the content
		// typea s application/json
		given().contentType("application/json") // type of the data format
				.body(data) // the above data of sachin and sdet should be send to the body
				.when().post("https://reqres.in/api/users")// endpoint
				.then().statusCode(201).body("name", equalTo("Sachin"))// validating the name in the response
				.log() // print
				.body();

	}

}
