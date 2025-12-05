package Day02_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class usingORGJSONLIBRARY 
{
	public class CreatingPOSTrequestsinDifferentWays 
	{
		int id;
		
		//using ORG.JSON LIBRARY
		 @Test(priority=1)
		 void UsingOrgjsonlibrary()
		 {
			 JSONObject data=new JSONObject();
			  data.put("name","Banana");
			  data.put("location", "France");
			  data.put("phone", "5123156646");
			  
			  String coursesArr[]= {"C","C++"};
			  data.put("courses", coursesArr);
			  
			 given()
			  	.contentType("application/json")
			  	.body(data.toString())
			  	
			  .when()
			  	.post("http://localhost:3000/students")
			  	
			  	
			  .then()
			  	.statusCode(201)
			  	.body("name", equalTo("Banana"))
			  	.body("location", equalTo("France"))
			  	.body("phone", equalTo("5123156646"))
			  	.body("courses[0]", equalTo("C"))
			  	.body("courses[1]", equalTo("C++"))
			  	.header("Content-Type", "application/json")
			  	.log().all();
			  	
		 }
		  
		 @Test(priority = 2)
		 void testDelete() {
			 given()

			 .when()
			 	.delete("http://localhost:3000/students/9bdd")

	        .then()
	        	.statusCode(200);   // or 204 depending on json-server
	}
}
}
