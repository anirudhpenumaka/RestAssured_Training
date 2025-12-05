package Day07_RestAssured;

import com.github.javafaker.Faker;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;
import org.testng.annotations.Test;

public class JavaFaker 
{
	@Test
	public void testGenerateDummyData() {

	    Faker faker = new Faker();

	    String fullname  = faker.name().fullName();
	    String firstname = faker.name().firstName();
	    String lastname  = faker.name().lastName();
	    
	    String username  = faker.name().username();
	    String password  = faker.internet().password();

	    String phoneno   = faker.phoneNumber().cellPhone();
	    String email     = faker.internet().safeEmailAddress();

	    String company   = faker.company().name();
	    String jobTitle  = faker.job().title();
	    String address   = faker.address().fullAddress();
	    String businessCC = faker.business().creditCardNumber();

	    System.out.println("Full Name : " + fullname);
	    System.out.println("First Name: " + firstname);
	    System.out.println("Last Name : " + lastname);

	    System.out.println("Username  : " + username);
	    System.out.println("Password  : " + password);

	    System.out.println("Phone No  : " + phoneno);
	    System.out.println("Email     : " + email);

	    System.out.println("Company   : " + company);
	    System.out.println("Job Title : " + jobTitle);
	    System.out.println("Address   : " + address);
	    System.out.println("CreditCard: " + businessCC);
	}
}
