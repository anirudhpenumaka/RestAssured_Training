package Day05_RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.List;
import org.testng.annotations.Test;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import junit.framework.Assert;



public class XMLresponse 
{
	//@Test
	void responsexml01()
	{
		given()
		
		.when()
			.get("https://www.w3schools.com/xml/plant_catalog.xml")
		
		.then()
			.statusCode(200)
			.body("CATALOG.PLANT[0].COMMON", equalTo("Bloodroot"));
	}
	
	//@Test
		void responsexml02()
		{
			Response res=given()
			
			.when()
				.get("https://www.w3schools.com/xml/plant_catalog.xml");
			
			Assert.assertEquals(res.getStatusCode(),200);
			Assert.assertEquals(res.header("Content-Type"),"text/xml");
			
			String plantname=res.xmlPath().get("CATALOG.PLANT[0].COMMON").toString();
			Assert.assertEquals(plantname, "Bloodroot");
		}
	
	@Test
	void responsexml03()
	{
		Response res=given()
		
		.when()
			.get("https://www.w3schools.com/xml/plant_catalog.xml");
		
		XmlPath xmlobj=new XmlPath(res.asString());
		//no of plants
		List<String> plantlist=xmlobj.getList("CATALOG.PLANT");
		Assert.assertEquals(plantlist.size(), 36);
		
		//Name of plants and whether specific plant is available in the list or not
		boolean status=false;
		List<String> plantname=xmlobj.getList("CATALOG.PLANT.COMMON");
		for(String plant_name:plantname)
		{
			System.out.println(plant_name);
			
			//to check if specific plant is plant in the list or not
			if(plant_name.equals("Liverleaf"))
			{
				status=true;
				break;
			}
		}
		
		Assert.assertEquals(status, true);
		
		
	}
}
