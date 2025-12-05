package Day02_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class externalFILE 
{
	@Test
	void externalfilePOST() throws FileNotFoundException
	{
		//File f=new File(".//Basic.json");
		File f=new File("C:\\API Testing\\RestAssured API\\RestAssured_Training\\src\\test\\java\\Day02_RestAssured\\body.json");
		FileReader fr=new FileReader(f);
		
		JSONTokener jt=new JSONTokener(fr);
		
		JSONObject data=new JSONObject(jt);
		
		given()
	  	.contentType("application/json")
	  	.body(data.toString())
	  	
	  .when()
	  	.post("http://localhost:3000/students")
	  	
	  	
	  .then()
	  	.statusCode(201)
	  	.body("name", equalTo("John"))
	  	.body("location", equalTo("India"))
	  	.body("phone", equalTo("98563215"))
	  	.body("courses[0]", equalTo("Java"))
	  	.body("courses[1]", equalTo("Selenium"))
	  	.header("Content-Type", "application/json")
	  	.log().all();
	}
}
