package Day08_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class CreateUser 
{
	@Test
	void CreateUser(ITestContext context)
	{
		Faker faker=new Faker();
		JSONObject data=new JSONObject();
		
		data.put("name", faker.name().fullName());
		data.put("gender","Male");
		data.put("email", faker.internet().safeEmailAddress());
		data.put("status", "inactive");
		
		String bearerToken="7a6e044dfb3e916621295e51787dab945173121eef774817dea48f4d0a198ba7";
		
		int id=given()
				.header("Authorization","Bearer "+bearerToken)
				.contentType("application/json")
				.body(data.toString())
		.when()
			.post("https://gorest.co.in/public/v2/users")
			.jsonPath().getInt("id");
		System.out.println(id);
		
		context.setAttribute("user_id", id);
	}
}
