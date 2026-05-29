package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payloads.User;
import io.restassured.response.Response;

public class UserEndPoints extends User{
	
	public static Response createuser(User payload) {
		
		Response response=given()
			.contentType("application/json")
			.header("accept","application/json")
			.body(payload)
		.when()
			.post(Routes.user_post_url);
		
		return response;
	
	}
	
	public static Response readUser(String username) {
		
		Response response=given()
			.pathParam("username", username)
		.when()
			.get(Routes.user_get_url);
		
		return response;
	
	}
	
	public static Response updateUser(String username,User payload) {
		
		Response response=given()
				.contentType("application/json")
				.header("accept","application/json")
				.pathParam("username", username)
				.body(payload)
		.when()
			.put(Routes.user_update_url);
		
		return response;
	
	}
	
	public static Response deleteUser(String username) {
		
		Response response=given()
				.pathParam("username", username)
		.when()
			.delete(Routes.user_delete_url);
		
		return response;
	
	}
}
