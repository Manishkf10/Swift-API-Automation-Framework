package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ExplainingWrittingScript {
	
	@Test(description="explained way to write request")
	public void loginTest1() {
		
		baseURI="https://swift.techwithjatin.com/";//this used internally by post(baseURI+end point)
		
		RequestSpecification x=RestAssured.given();
		RequestSpecification y=x.header("content-type","application/json");
		RequestSpecification z=y.body("{\"username\":\"manishkumarkf13@gmail.com\",\"password\":\"8802403589\"}");
		
		Response response=z.post("/api/auth/login");//end point
		 
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
	
	}

	@Test(description="optimize way to write request")
	public void loginTest() {
		
		//no use of RequestSpecification due to static import
		Response response=given()
							.baseUri("https://swift.techwithjatin.com/")
							.header("content-type","application/json")
							.body("{\"username\":\"manishkumarkf13@gmail.com\",\"password\":\"8802403589\"}")
							.post("/api/auth/login");
		 
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
	
	}
	
}
