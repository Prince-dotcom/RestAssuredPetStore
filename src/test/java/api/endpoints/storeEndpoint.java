package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payloads.Store;
import io.restassured.response.Response;

public class storeEndpoint extends Store {

public static Response createOrder(Store payload) {
		
		Response response=given()
			.contentType("application/json")
			.header("accept","application/json")
			.body(payload)
		.when()
			.post(Routes.store_post_url);
		
		return response;
	
	}
	
	public static Response readOrder(String orderid) {
		
		Response response=given()
			.pathParam("orderId", orderid)
		.when()
			.get(Routes.store_get_url);
		
		return response;
	
	}
	
	
	public static Response deleteOrder(String orderid) {
		
		Response response=given()
				.pathParam("orderId", orderid)
		.when()
			.delete(Routes.store_delete_url);
		
		return response;
	
	}
}
