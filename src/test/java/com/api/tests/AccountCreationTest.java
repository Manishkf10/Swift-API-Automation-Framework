package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;
import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class AccountCreationTest {

	public Faker faker;
	@Test
	public void createAccount() {
		
		faker=new Faker();
		
		SignUpRequest payload=new SignUpRequest.Builder()
									.userName(faker.name().username())
									.firstName(faker.name().firstName())
									.lastName(faker.name().lastName())
									.email(faker.internet().safeEmailAddress())
									.password(faker.internet().password(5,10))
									.mobileNumber(faker.number().digits(10))
									.build();
		AuthService auth=new AuthService();
		System.out.println(payload.toString());
		Response response=auth.signUp(payload);
		System.out.println(response.asPrettyString());
		Assert.assertEquals(response.statusCode(), 200);
		
		
	}
}
