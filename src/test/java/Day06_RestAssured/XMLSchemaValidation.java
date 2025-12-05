package Day06_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import junit.framework.Assert;

public class XMLSchemaValidation 
{
	@Test
	void xmlSchemaValidation()
	{
		given()
		
		.when()
			.get("https://www.w3schools.com/xml/plant_catalog.xml")
			
		.then()
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("plant.xsd"));
	}
}
