package Day06_RestAssured;

import Day02_RestAssured.POJOclass;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.io.File;
import org.json.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import junit.framework.Assert;

public class SerializationANDDeserialization 
{
	//@Test
	void convertPOJO2JSOn() throws JsonProcessingException
	{
		 Student stuobj=new Student();
		 
		 stuobj.setName("Banana");
		 stuobj.setLocation("France");
		 stuobj.setPhone("5123156646");
		 String coursesArr[]= {"C","C++"};
		 stuobj.setCourses(coursesArr); 
		  
		 ObjectMapper objMapper=new  ObjectMapper();
		 
		String jsondata= objMapper.writerWithDefaultPrettyPrinter()
		 	.writeValueAsString(stuobj);
		
		System.out.println(jsondata);
	}
	
	@Test
	void convertJSONtoPOJO() throws JsonMappingException, JsonProcessingException
	{
		String jsondata="{\r\n"
				+ "  \"name\" : \"Banana\",\r\n"
				+ "  \"location\" : \"France\",\r\n"
				+ "  \"phone\" : \"5123156646\",\r\n"
				+ "  \"courses\" : [ \"C\", \"C++\" ]\r\n"
				+ "}";
				
		ObjectMapper stuobj=new  ObjectMapper();
		Student stupojo=stuobj.readValue(jsondata, Student.class);
		
		System.out.println(stupojo.getName());
		System.out.println(stupojo.getLocation());
		System.out.println(stupojo.getPhone());
		System.out.println(stupojo.getCourses()[0]);
		System.out.println(stupojo.getCourses()[1]);
	}
}
