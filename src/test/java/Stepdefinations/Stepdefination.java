package Stepdefinations;

import static org.junit.Assert.assertEquals;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.testData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import junit.framework.Assert;

public class Stepdefination {
	
	//testData data= new testData();
	 User userPayload;
	 Response response;
	 //testData data = new testData();
	
	 //Create User
	 
	@Given("I have a user with id {int} and usename {string}")
	public void i_have_a_user_with_id_and_usename(Integer id, String username) {
		
		System.out.println("Test");
			
		testData data = new testData();
         userPayload = data.createUserPayload(id,username);
                  
	   	}

	
	@When("I send a POST request to create the user")
	public void i_send_a_post_request_to_create_the_user() {
		System.out.println("Test1");
		response = UserEndpoints.createUser(userPayload);
        response.then().log().all();
        
	}
	@Then("the response status code should be {int}")
	public void the_response_status_code_should_be(Integer expectedStatusCode) {
		System.out.println("Test2");
		assertEquals(expectedStatusCode.intValue(), response.getStatusCode());
	}
	
	//Get user by user name
	
	
	@Given("the user with username {string} exists")
	public void the_user_with_username_exists(String username) {
	    // Create test payload with dummy data for given username
	    testData data = new testData();
	    //userPayload = data.createUserPayload(999, username);  // Using 999 as a default ID
	    UserEndpoints.createUser(userPayload); // Ensure the user exists before GET
	}

	@When("I send a GET request to retrieve the user")
	public void i_send_a_get_request_to_retrieve_the_user() {
	    // Store GET response for validation
		System.out.println("geeeeeeeeeeeeeeeeee");
	    response = UserEndpoints.getUser(userPayload.getUsername());
	    System.out.println(response.asString());
	    response.then().log().all(); // Optional logging
	}

	@Then("the response should contain username {string}")
	public void the_response_should_contain_username(String expectedUsername) {
	    // Extract actual username from response JSON and compare
	    String actualUsername = response.jsonPath().getString("username");
	    assertEquals(expectedUsername, actualUsername);
	}

	
}
