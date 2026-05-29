package api.testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints2;
import api.payloads.User;
import io.restassured.response.Response;

public class UserTests2 {

	Faker fake;
	public Logger logger;
	User userPayload;
	@BeforeTest
	public void setup() {
		
		fake=new Faker();

		userPayload=new User();

		userPayload.setId(fake.idNumber().hashCode());
		userPayload.setUsername(fake.name().username());
		userPayload.setFirstName(fake.name().firstName());
		userPayload.setEmail(fake.internet().emailAddress());
		userPayload.setLastName(fake.name().lastName());
		userPayload.setPassword(fake.internet().password());
		userPayload.setPhone(fake.phoneNumber().cellPhone());
       	
		logger=(Logger) LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority=1)
	public void testpostuser() {
		
		logger.info("===================creating user================================");
		Response res=UserEndPoints2.createuser(userPayload);
		res.then().log().all();
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info("===================created user================================");
		
	}
	
	@Test(priority=2)
	public void testgetuser() {
		
		logger.info("===================getting user================================");
		Response res=UserEndPoints2.readUser(this.userPayload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	
		logger.info("===================got the user================================");
	}
	
	@Test(priority=3)
	public void testupdateuser() {
		
		logger.info("===================updating user================================");
		
		userPayload.setFirstName(fake.name().firstName());
		userPayload.setEmail(fake.internet().emailAddress());
		userPayload.setLastName(fake.name().lastName());
		
		Response res=UserEndPoints2.updateUser(this.userPayload.getUsername(),userPayload);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	
		Response updated_response=UserEndPoints2.readUser(this.userPayload.getUsername());
		System.out.println(updated_response.getBody().asString());
		Assert.assertEquals(updated_response.getStatusCode(), 200);
		
		logger.info("===================updated user================================");
	}
	
	@Test(priority=4)
	public void testdeleteuserByname() {
		
		logger.info("===================deleting user================================");
		Response res=UserEndPoints2.deleteUser(this.userPayload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info("===================deleted user================================");

	}
}
