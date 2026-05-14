package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UserProfileManagementService;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileUpdateRequest;
import com.api.models.response.LoginResponse;
import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class UpdateProfileTest {
	
	public Faker faker;

	@Test
	public void updateProfileTest() {
		
		
		AuthService auth=new AuthService();
		Response response=auth.login(new LoginRequest("manishkumarkf13@gmail.com", "8802403589"));
		System.out.println(response.asPrettyString());
		LoginResponse loginResponse=response.as(LoginResponse.class);
		
		String token=loginResponse.getToken();
	/*	
		UserProfileManagementService user=new UserProfileManagementService();
		response=user.getProfile(token);
		System.out.println(response.asPrettyString());
		
		UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse.getUsername());
	*/	
		faker=new Faker();
		ProfileUpdateRequest payload=new  ProfileUpdateRequest.Builder()
				.firstName(faker.name().firstName())
				.lastName(faker.name().lastName())
				.mobileNumber(faker.number().digits(10))
				.email(faker.internet().emailAddress())
				.build();
		System.out.println(payload.toString());
		UserProfileManagementService user=new UserProfileManagementService();
		response=user.updateProfile(payload, token);
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
}
