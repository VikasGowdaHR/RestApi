package specBuilder;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spec_builder_runner {
    
    // Define base URL and endpoint
    String baseurl = "https://www.shoppersstack.com/shopping/";
    String Register_as_a_shopper_endpoint = "shoppers";
    String getShopperEndpoint = "shoppers/"; 

    @Test
    public void Create() {
    	
    	@SuppressWarnings("deprecation")
		String r_email = "admin"+RandomStringUtils.randomAlphanumeric(5)+"@gmail.com";
    	 
    	ReadProperty rp = 

        SpecBuilder sp = new SpecBuilder();

        // Request Body
        String payload = "{\r\n"
                + "  \"city\": \"Bengaluuru\",\r\n"
                + "  \"country\": \"Indiaa\",\r\n"
                + "  \"email\": \"h.vishwaas4498@gmail.com\",\r\n"
                + "  \"firstName\": \"Vishnnu\",\r\n"
                + "  \"gender\": \"MALE\",\r\n"
                + "  \"lastName\": \"Madduur\",\r\n"
                + "  \"password\": \"Test@123\",\r\n"
                + "  \"phone\": 8868888888,\r\n"
                + "  \"state\": \"Marchesisi\",\r\n"
                + "  \"zoneId\": \"ALPHA\"\r\n"
                + "}";

        // Build Request Spec
        RequestSpecification req = sp.request(payload, "application/json");

        // Build Response Spec
        ResponseSpecification res = sp.response(201, "HTTP/1.1 201 ", 300001);

        // ***** Execute Request *****
        Response response = RestAssured
                .given()
                .spec(req)
                .when()
                .post(baseurl + Register_as_a_shopper_endpoint)
                .then()
                .spec(res)
                .extract()
                .response();

        // ***** Extract values from response *****
        JsonPath jp = new JsonPath(response.asPrettyString());
        String shopperID = jp.getString("data.userId");
        String email = jp.getString("data.email");

        // ***** Save into property file *****
        WriteProperty wp = new WriteProperty();
        wp.writeProperty("shopperID", shopperID);
        wp.writeProperty("email", email);

        System.out.println("Shopper Registered Successfully!");
        System.out.println("Shopper ID: " + shopperID);
        System.out.println("Email Saved: " + email);
    }
    
    @Test
    public void GetShopperDetails() {

        // Load property file
        ReadProperty rp = new ReadProperty();
        String shopperID = rp.getProperty("shopperID");

        SpecBuilder sp = new SpecBuilder();

        // Build Request
        RequestSpecification req = sp.request("", "application/json");

        // Build Response Spec
        ResponseSpecification res = sp.response(200, "HTTP/1.1 200 ", 300001);

        // ***** Execute GET *****
        Response response = RestAssured
                .given()
                .spec(req)
                .when()
                .get(baseurl + getShopperEndpoint + shopperID)
                .then()
                .spec(res)
                .extract()
                .response();

        // ***** Print full response *****
        System.out.println("GET Response:");
        System.out.println(response.asPrettyString());

        // ***** Extract some sample fields *****
        JsonPath jp = new JsonPath(response.asPrettyString());
        String email = jp.getString("data.email");
        String firstName = jp.getString("data.firstName");

        System.out.println("Email: " + email);
        System.out.println("First Name: " + firstName);
    }
}
}

