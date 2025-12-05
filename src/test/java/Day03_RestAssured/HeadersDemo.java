package Day03_RestAssured;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;


public class HeadersDemo 
{
	//@Test
	void testHeader()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
			.header("Server","gws");
	}
	
	@Test
	void getHeaderinfo()
	{
		Response res=given()
				.when()
				.get("https://www.google.com/");
		
		//get single header info
			//String singleHeader=res.getHeader("Server");
			//System.out.println(singleHeader);
			
		//multiple headers info	
			Headers myheaders=res.getHeaders();

			for(Header hd:myheaders)
			{
				System.out.println(hd.getName()+"   "+hd.getValue());
			}
	}
}
