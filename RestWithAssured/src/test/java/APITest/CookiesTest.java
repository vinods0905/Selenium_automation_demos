package APITest;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesTest {
	@Test
	public void getAllcookies() {
		given().when().get("https://google.com").then().log().cookies();
	}

	@Test
	public void getSingleCookies() {

		// "AEC=AVYB7cpEdIHHPL9ZlDNQHOL1NiAtlZFOpbJ1GKrES7JW_QbmNtaBXOUHBGo;Path=/;Domain=.google.com;Secure;HttpOnly;Expires=25/04/25,
		// 9:41 am;SameSite=lax\n"
		// +
		// "NID=518=fqi00begXBJeAS4MuYd3F9tX5MC1uu6WMGIKekV3AtAFoMj0iMWCj52Ske_6POaSHWuNDHdSnbzkhE_yuaUCfBcgodO2pl_JL1KJ8vwRtZkwJO2QyuyERkiJLv9kLrBCBqU8G6wlma8APTUqiWInphDQFXqlbycf6Y59TABGwSkRbPnbDa2um1q4x7W6uD9yviYO;Path=/;Domain=.google.com;HttpOnly;Expires=28/04/25,
		// 9:41 am\n"
		// + "PASSED: getAllcookies"
		// response class (interface)
		Response res = given().when().get("https://google.com");
		System.out.println("get single cookies from response " + res.cookie("AEC"));
	}
}
