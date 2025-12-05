package Day06_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import junit.framework.Assert;


public class JSONSchemaValidation 
{
	@Test
	void jsonschemavalidation() {

	    given()
	    .when()
	        .get("http://localhost:3000/store")
	    .then()
	    .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("storeSchema.json"));


	}
}
