package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class GetProfileTest {

	@Test
	public void getProfileTest() {
		
		AuthService auth=new AuthService();
		Response response= auth.login(new LoginRequest("manishkumarkf13@gmail.com", "8802403589"));
		
		LoginResponse loginResponse=response.as(LoginResponse.class);
		String token=loginResponse.getToken();
		
		UserProfileManagementService profile=new UserProfileManagementService();
	
		response=profile.getProfile(token);
	
		System.out.println(response.asPrettyString());
		UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
		Assert.assertEquals(userProfileResponse.getUsername(), "manishkumarkf13@gmail.com");
		Assert.assertEquals(response.statusCode(), 200);
		
		
	}
}
