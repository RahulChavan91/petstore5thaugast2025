package api.endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import api.payload.User;

//Created for perform CRUD operation

public class UserEndpoints {
	
	public static Response createUser(User payload)
	{
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.log().all() 
		.when()
		.post(Routes.post_createuser_url);
		
		return response;
						
	}
	
	
	public static Response getUser(String userName)
	{
		
		Response response = given()
		.pathParam("username", userName)
			
		.when()
		.get(Routes.get_user_url);
		
		return response;
						
	}
	
	public static Response updateUser(String userName,User payload)
	{
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.body(payload)
		
		.when()
		.put(Routes.update_user_url);
		
		return response;
						
	}
	
	public static Response deleteUser(String userName)
	{
		
		Response response = given()
		.pathParam("username", userName)
			
		.when()
		.delete(Routes.delete_user_url);
		
		return response;
						
	}
	
	
	
	

}
