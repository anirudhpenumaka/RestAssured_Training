package Day03_RestAssured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;
import org.testng.annotations.Test;

public class PathANDQueryParameters 
{
	@Test
	void PathANDQueryParameters()
	{
		
		
		given()
			.pathParam("mypath", "users")
			.queryParam("page", 2)
			.queryParam("id", 5)
			
		.when()
			.get("https://reqres.in/api/{mypath}?page=2&id=5")
			
		.then()
		.statusCode(200)
		.log().all();
	}
}
