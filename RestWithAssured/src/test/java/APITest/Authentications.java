package APITest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class Authentications {
	@Test
	public void BasicAuthentication() {
		given().auth().basic("postman", "password").when().get("https://postman-echo.com/basic-auth").then()
				.statusCode(200).body("authenticated", equalTo(true)).log().all();
	}

	@Test
	public void DigestAuthentication() {

		given().auth().digest("postman", "password").when().get("https://postman-echo.com/basic-auth").then()
				.statusCode(200).body("authenticated", equalTo(true)).log().all();
	}

	// we are putting extra layer on the top of basic authentication
	@Test
	public void PremeetiveAuthentication() {

		given().auth().preemptive().basic("postman", "password").when().get("https://postman-echo.com/basic-auth")
				.then().statusCode(200).body("authenticated", equalTo(true)).log().all();
	}

	@Test
	public void BrearerAuthentication() {

		String bearerToken = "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";
		given().headers("Authorization", "Bearer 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").when()
				.get("https://api.github.com/user/repos").then().statusCode(200).log().all();
	}

	// below one oauth 1.0 there are 4 parameteres and we have funcion oauth
	@Test
	public void testOauthAuthentication() {

		given().auth().oauth("consumerkey", "consumersecret", "accessToken", "tokenSecret").when().get("endPoints")
				.then().statusCode(200).log().all();
	}
	// below one oauth 2.0 there are 2 parameters and we have function oauth2

	@Test
	public void testOauth2Authentication() {

		given().auth().oauth2("accessToken").when().get("endPoints").then().statusCode(200).log().all();
	}

}
