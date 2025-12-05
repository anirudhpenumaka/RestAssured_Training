package Day02_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class POJOclassMain 
{
	//using POJO CLASS
		 @Test(priority=1)
		 void UsingPOJO()
		 {
			 POJOclass data=new POJOclass();
			 
			  data.setName("Banana");
			  data.setLocation("France");
			  data.setPhone("5123156646");
			  
			  String coursesArr[]= {"C","C++"};
			  data.setCourses(coursesArr); 
			 
			 given()
			  	.contentType("application/json")
			  	.body(data)
			  	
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
			 	.delete("http://localhost:3000/students/dedd")

	       .then()
	       	.statusCode(200);   // or 204 depending on json-server
	}
}
