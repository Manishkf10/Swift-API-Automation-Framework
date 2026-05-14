package com.api.filters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class LoggingFilter implements Filter{

	private static final Logger log=LogManager.getLogger(LoggingFilter.class);
	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		
		logsRequest(requestSpec);//intercept request and pass to logsRequest()
		Response response=ctx.next(requestSpec, responseSpec);//continue request/reponse
		logsResponse(response);//pass response for logs generation
		return response;
	}
	
	public void logsRequest(FilterableRequestSpecification request) {
		log.info("BASE URI : "+request.getBaseUri());
		log.info("Request Header : "+request.getHeaders());
		log.info("Request Payload : "+request.getBody());
	}
	
	public void logsResponse(Response response) {
		log.info("Status Code : "+response.getStatusCode());
		log.info("Request Header : "+response.getHeaders());
		log.info("Response Body : "+response.getBody());
		
	}

}
