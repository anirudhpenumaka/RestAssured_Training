package Day05_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;


public class FileUploadandDownload 
{
	// @Test
	void singlefileUpload()
	{
		File myfile=new File("C:\\API Testing\\files\\Text01.txt");
		
		given()
			.multiPart("file",myfile)
			.contentType("multipart/form-data")
		.when()
			.post("http://localhost:9090/files/upload")
		.then()
			.statusCode(200)
			.body("fileName",equalTo("Text01.txt"))
			.log().all();
		
	}
	
	//@Test
	void multiplefilesUpload()
	{
		File myfile01=new File("C:\\API Testing\\files\\Text01.txt");
		File myfile02=new File("C:\\API Testing\\files\\Text02.txt");
		
		given()
		.multiPart("files",myfile01)
		.multiPart("files",myfile02)
		.contentType("multipart/form-data")
	.when()
		.post("POST http://localhost:9090/files/uploadMultiple")
	.then()
		.statusCode(200)
		.body("[0].fileName",equalTo("Text01.txt"))
		.body("[1].fileName",equalTo("Text02.txt"))
		.log().all();
	}
}
