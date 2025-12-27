package shoppersStack;

import java.util.UUID;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ShopperStack {
int id;	
	@Test
	public void Register()
	{
		// Generate random email
        String email = "user" + UUID.randomUUID().toString().substring(0, 6) + "@gmail.com";
        System.out.println("Generated Email: " + email);
        
		Response res = RestAssured.
		given().relaxedHTTPSValidation().body("{\r\n"
				+ "  \"city\": \"Bengaluuru\",\r\n"
				+ "  \"country\": \"Indiaa\",\r\n"
				+ "  \"email\": \"+email+\",\r\n"
				+ "  \"firstName\": \"Vishnnu\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Madduur\",\r\n"
				+ "  \"password\": \"Test@123\",\r\n"
				+ "  \"phone\": 8868888888,\r\n"
				+ "  \"state\": \"Marchesisi\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}").contentType("application/json").
		when().post("https://www.shoppersstack.com/shopping/shoppers").
		then().statusCode(201).extract().response();
		String jsonbody = res.asPrettyString();
		System.out.println(jsonbody);
		JsonPath jp = new JsonPath(jsonbody);
		id = jp.get("data.userId");
		System.out.println("Registered as Shopper"  +id);
	}

}
