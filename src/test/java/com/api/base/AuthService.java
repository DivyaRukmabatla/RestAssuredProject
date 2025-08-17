package com.api.base;

import io.restassured.response.Response;

public class AuthService extends BaseService {
	//Base path is contact it should be upper case and should be of final and  static 
	private static final String BASE_PATH ="/api/auth/";
	//login end point belongs to auth service 
	public Response login(String payload) {
		return postRequest(payload, BASE_PATH+"login");
	}
}
