package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payloads.Pet;
import io.restassured.response.Response;

public class petendpoint extends Pet{

public static Response createpet(Pet payload) {
		
		Response response=given()
			.contentType("application/json")
			.header("accept","application/json")
			.body(payload)
		.when()
			.post(Routes.pet_post_url);
		
		return response;
	
	}
	
	public static Response readpetdetail(String petid) {
		
		Response response=given()
			.pathParam("petId", petid)
		.when()
			.get(Routes.pet_get_url);
		
		return response;
	
	}
	
	public static Response updatePet(String petid,Pet payload) {
		
		Response response=given()
				.contentType("application/json")
				.header("accept","application/json")
				.pathParam("petId", petid)
		.when()
			.put(Routes.pet_update_url);
		
		return response;
	
	}
	
	public static Response deletePet(String petid) {
		
		Response response=given()
				.pathParam("petId", petid)
		.when()
			.delete(Routes.pet_delete_url);
		
		return response;
	
	}
}
