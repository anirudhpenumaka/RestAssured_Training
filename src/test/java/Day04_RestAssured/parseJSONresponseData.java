package Day04_RestAssured;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;



public class parseJSONresponseData 
{
	@Test(priority=1)
	void jsonResponseData01()
	{
		//Apporach01
		/*
		given()
			.contentType(ContentType.JSON)
		.when()
			.get("http://localhost:3000/store")
			
		.then()
			.statusCode(200)
			.header("Content-Type", "application/json")
			.body("book[3].title", equalTo("The Lord of the Rings"));
			*/
		
		//Approach02
		/*
		 * Response res=given()
		
				.contentType(ContentType.JSON)
				.when()
					.get("http://localhost:3000/store");
				
				Assert.assertEquals(res.getStatusCode(),200); //validation 01
				Assert.assertEquals(res.header("Content-Type"),"application/json"); //validation 02
				
				String bookname=res.jsonPath().get("book[3].title").toString();
				Assert.assertEquals(bookname,"The Lord of the Rings");
				 */
	}
	
	@Test(priority=2)
	void jsonResponseData02()
	{
		Response res=given()
				
				.contentType(ContentType.JSON)
			.when()
					.get("http://localhost:3000/store");
		
		JSONObject jo = new JSONObject(res.asString());
			
		//printing all books
			for(int i=0;i<jo.getJSONArray("book").length();i++)
			{
				String booktitle=jo.getJSONArray("book").getJSONObject(i).get("title").toString();
				System.out.println(booktitle);
			}
			
			//searching a book
			boolean status=false;
			for(int i=0;i<jo.getJSONArray("book").length();i++)
			{
				String booktitle=jo.getJSONArray("book").getJSONObject(i).get("title").toString();

				if(booktitle.equals("The Lord of the Rings"))
				{
					status=true;
					break;
				}
			}
			Assert.assertEquals(status, true);
			
			//calculation the sum of price of books
			double totalprice=0;
			
			for(int i=0;i<jo.getJSONArray("book").length();i++)
			{
				String price=jo.getJSONArray("book").getJSONObject(i).get("price").toString();
				
				totalprice=totalprice+Double.parseDouble(price);
			}
			System.out.println(totalprice);
			Assert.assertEquals(totalprice, 526.0);
	}
}
