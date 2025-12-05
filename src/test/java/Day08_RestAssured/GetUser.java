package Day08_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

public class GetUser 
{
	@Test
	void getuser(ITestContext context)
	{
		int id=(int) context.getAttribute("user_id");
		String bearerToken="7a6e044dfb3e916621295e51787dab945173121eef774817dea48f4d0a198ba7";
		
		given()
			.header("Authorization","Bearer "+bearerToken)
			.pathParam("id", id)
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
			
		.then()
			.statusCode(200)
			.log().all();
	}
}
