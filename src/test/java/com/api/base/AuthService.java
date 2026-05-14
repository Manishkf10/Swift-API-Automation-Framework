package com.api.base;

import java.util.HashMap;

import io.restassured.response.Response;

public class AuthService extends BaseService{

	public static final String BASE_PATH="/api/auth/";
	
	public Response login(Object payload) {
		return postRequest(payload, BASE_PATH+"login");
	}
	
	public Response signUp(Object payload) {
		return postRequest(payload, BASE_PATH+"signup");
	}
	
	public Response forgetPassword(String email) {
		HashMap<String, String> payload=new HashMap<>();//use this as payload b'coz only 1 pair of data required
		payload.put("email", email);
		return postRequest(payload, BASE_PATH+"forgot-password");
	}
	
	
	
}
