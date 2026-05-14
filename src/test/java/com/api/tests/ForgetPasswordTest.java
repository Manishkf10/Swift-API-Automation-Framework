package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;

import io.restassured.response.Response;

public class ForgetPasswordTest {

	@Test
	public void forgetPasswordTest() {
		AuthService auth=new AuthService();
		
		Response response =auth.forgetPassword("manishkumarkf13@gmail.com");
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
}
