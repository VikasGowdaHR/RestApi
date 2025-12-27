package restfulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Create_booking {

    public static int id;   // GLOBAL VARIABLE

    @Test(priority = 0)
    public void Create() {

        Response res = RestAssured
                .given()
                .contentType("application/json")
                .body("{\r\n"
                        + "    \"firstname\" : \"Vishwas\",\r\n"
                        + "    \"lastname\" : \"Gowda\",\r\n"
                        + "    \"totalprice\" : 111,\r\n"
                        + "    \"depositpaid\" : true,\r\n"
                        + "    \"bookingdates\" : {\r\n"
                        + "        \"checkin\" : \"2026-01-01\",\r\n"
                        + "        \"checkout\" : \"2026-01-02\"\r\n"
                        + "    },\r\n"
                        + "    \"additionalneeds\" : \"Breakfast\"\r\n"
                        + "}")
                .when()
                .post("https://restful-booker.herokuapp.com/booking")
                .then()
                .statusCode(200)
                .extract().response();

        String jsonbody = res.asPrettyString();
        System.out.println(jsonbody);

        JsonPath jp = new JsonPath(jsonbody);

        id = jp.getInt("bookingid");  // <-- STORE IN GLOBAL VARIABLE ONLY (NO int keyword)

        System.out.println("Created Booking ID: " + id);
        
        String ln = jp.getString("booking.bookingdates.checkout");
        System.out.println(ln);
    }

    @Test(priority = 1)
    public void GetBooking() {

        RestAssured
                .given()
                .pathParam("id", id)
                .when()
                .get("https://restful-booker.herokuapp.com/booking/{id}")
                .then()
                .statusCode(200)
                .log().body();

        System.out.println("Booking fetched: " + id);
    }


@Test(priority = 2)
public void UpdateBooking()
{
	RestAssured.
	given()
	.auth().preemptive().basic("admin", "password123")
	.pathParam("id", id)
	.body("{\r\n"
			+ "    \"firstname\" : \"Vishwas\",\r\n"
			+ "    \"lastname\" : \"Gowda\",\r\n"
			+ "    \"totalprice\" : 1001,\r\n"
			+ "    \"depositpaid\" : true,\r\n"
			+ "    \"bookingdates\" : {\r\n"
			+ "        \"checkin\" : \"2026-01-01\",\r\n"
			+ "        \"checkout\" : \"2026-01-02\"\r\n"
			+ "    },\r\n"
			+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
			+ "}")
	.contentType("application/json").
	when().put("https://restful-booker.herokuapp.com/booking/{id}").
	then().statusCode(200).log().all();
	System.out.println("Booking  updated");

}
@Test(priority = 3)
public void DeleteBooking()
{
	RestAssured.given().auth().preemptive().basic("admin", "password123").pathParam("id", id).
	when().delete("https://restful-booker.herokuapp.com/booking/{id}").
	then().statusCode(201).log().status();
	System.out.println("Booking  Deleted");

}
}
