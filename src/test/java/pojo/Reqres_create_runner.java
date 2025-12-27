package pojo;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;

public class Reqres_create_runner {

	@Test
	public void create() throws JsonProcessingException
	{
		Create_POJO pj = new Create_POJO();
		pj.setName("Vishwas");
		pj.setJob("Hunting");
		
		ObjectMapper obj = new ObjectMapper();
		String jsonbody = obj.writeValueAsString(pj);
				
		
		RestAssured.
		given().header("x-api-key","reqres-free-v1").body(jsonbody).contentType("application/json").
		when().post("https://reqres.in/api/users").
		then().statusCode(201).log().all();
	}

}

//Write a script to execute register as a shopper request by using POJO class