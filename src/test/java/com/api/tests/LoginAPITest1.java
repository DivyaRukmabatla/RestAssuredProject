package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;

import io.restassured.response.Response;
@Test
public class LoginAPITest1 {
	public void loginTest() {
		AuthService authservice = new AuthService();
		Response response = authservice.login("{\"username\":\"uday1234\",\"password\":\"uday1234\"}");
		System.out.println(response.asPrettyString());
		
	}

}
