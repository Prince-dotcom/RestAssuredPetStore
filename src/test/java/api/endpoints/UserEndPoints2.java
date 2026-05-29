package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payloads.User;
import io.restassured.response.Response;

public class UserEndPoints2 extends User{
	
	static ResourceBundle get_url() {
		
		ResourceBundle routes=ResourceBundle.getBundle("routes"); //load the property file
		return routes;
	}
	
	public static Response createuser(User payload) {
		
		String post_url=get_url().getString("post_url");
		
		Response response=given()
			.contentType("application/json")
			.header("accept","application/json")
			.body(payload)
		.when()
			.post(post_url);
		
		return response;
	
	}
	
	public static Response readUser(String username) {
		
		String get_url=get_url().getString("get_url");
		Response response=given()
			.pathParam("username", username)
		.when()
			.get(get_url);
		
		return response;
	
	}
	
	public static Response updateUser(String username,User payload) {
		

		String put_url=get_url().getString("put_url");
		
		Response response=given()
				.contentType("application/json")
				.header("accept","application/json")
				.pathParam("username", username)
				.body(payload)
		.when()
			.put(put_url);
		
		return response;
	
	}
	
	public static Response deleteUser(String username) {

		String delete_url=get_url().getString("delete_url");
		Response response=given()
				.pathParam("username", username)
		.when()
			.delete(delete_url);
		
		return response;
	
	}
}
