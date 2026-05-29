package api.testcases;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTEST {

	
	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	void createUser(String userID,String username, String firstName,String lastName,String email,String password,String phone ) {
	
		User payload=new User();
		
		payload.setId(Integer.parseInt(userID));
		payload.setEmail(email);
		payload.setFirstName(firstName);
		payload.setLastName(lastName);
		payload.setPassword(password);
		payload.setPhone(phone);
		payload.setUsername(username);
		
		Response res=UserEndPoints.createuser(payload);
		Assert.assertEquals(res.getStatusCode(), 200);	
	}
	
	@Test(priority=2,dataProvider="Usernames",dataProviderClass=DataProviders.class)
	void testgetuser(String username) {
		
		Response resp=UserEndPoints.readUser(username);
		resp.then().log().all();
	}
	
	@Test(priority=3,dataProvider="Usernames",dataProviderClass=DataProviders.class)
	void testDeleteuser(String username) {
		
		Response resp=UserEndPoints.deleteUser(username);
		resp.then().log().all();
	}
}
