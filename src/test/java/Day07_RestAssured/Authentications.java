package Day07_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;
import org.testng.annotations.Test;

public class Authentications 
{
	@Test(priority=1)
	void basic()
	{
		given()
			.auth().basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
	}
	
	@Test(priority=2)
	void Digest()
	{
		given()
			.auth().digest("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
	}
	
	@Test(priority=3)
	void Preemptive()
	{
		given()
			.auth().preemptive().basic ("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
	}
	
	//@Test(priority = 4)
	public void testBearerTokenAuthentication() {

	    String bearerToken = "ghp_24pH0Icz1PKHClQ0tLwj57AuDYmtSz2fuYKP";

	    given()
	        .headers("Authorization", "Bearer " + bearerToken)

	    .when()
	        .get("https://api.github.com/user/repos")

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	
	//@Test(priority = 5)
	public void testOAuth1Authentication() {

	    given()
	        .auth().oauth(
	                "consumerKey",
	                "consumerSecret",
	                "accessToken",
	                "tokenSecret"
	        )

	    .when()
	        .get("url")

	    .then()
	        .statusCode(200)
	        .log().all();
	}
	
	//@Test(priority = 6)
	public void Oauth02() {

	    

	    given()
	        .auth().oauth2(null)

	    .when()
	        .get("https://api.github.com/user/repos")

	    .then()
	        .statusCode(200)
	        .log().all();
	}
}
