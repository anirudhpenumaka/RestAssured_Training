package Day03_RestAssured;
import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;


public class CookiesANDHeader {
	@Test
	void testCookies()
	{
		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
			.cookie("AEC","AaJma5s5x5zaOFGznP-bKysqcJfH9fwV1ixaiBVFROViwXS-A__rIIilu5Y")
			.log().all();
	}
	
	@Test
	void cookieinfo()
	{
		Response res=given()
				
				.when()
					.get("https://www.google.com/");
					
				//get single cookie infor
				//String cookie_value=res.getCookie("AEC");
				//System.out.println(cookie_value);
		
				//all cookie info
				Map<String,String> cookies=res.getCookies();
				//System.out.println(cookies.keySet());
		
		for(String k : cookies.keySet())
		{
		    String cookie_value = res.getCookie(k);
		    System.out.println(k + " : " + cookie_value);
		}
	}
}
