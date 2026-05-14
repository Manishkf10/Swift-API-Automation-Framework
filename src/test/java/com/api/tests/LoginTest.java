package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;


public class LoginTest {

	
	@Test(description = "Verifying login API of user service")
	public void verifyLogin() {
		LoginRequest payload=new LoginRequest("manishkumarkf13@gmail.com","8802403589");
		
		AuthService auth=new AuthService();
		System.out.println(payload.getPassword()+payload.getUsername());
		Response response= auth.login(payload);
		System.out.println(response.asPrettyString());
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		LoginResponse loginResponse= response.as(LoginResponse.class);
		
		System.out.println("Email: "+loginResponse.getEmail());
		System.out.println("Id: "+loginResponse.getId());
		System.out.println("Token :"+loginResponse.getToken());
	}
}
