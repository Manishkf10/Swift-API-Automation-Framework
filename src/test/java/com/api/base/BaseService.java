package com.api.base;

import static io.restassured.RestAssured.given;

import com.api.filters.LoggingFilter;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService {

	private static final String BASE_URL="https://swift.techwithjatin.com/";
	private RequestSpecification requestSpecification;
	
	/*static{
		RestAssured.filters(new LoggingFilter());
	}
	*/
	public BaseService() {
		requestSpecification=given().baseUri(BASE_URL);
	}
	
	
	
	protected void setAuthToken(String token) {
		requestSpecification.header("Authorization", "Bearer "+token);
	}
	
								//payload is Object type so any pojo class will pass	
	protected Response postRequest(Object payload, String endpoints) {
		
		return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoints);
	}
	
	protected Response getRequest(String endpoint) {
		return requestSpecification.contentType(ContentType.JSON).get(endpoint);
	}
	
	protected Response putRequest(Object payload,String endpoint) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).put(endpoint);
	}
}
