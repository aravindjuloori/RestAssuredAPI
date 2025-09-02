package day1;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

import java.util.HashMap;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

/*
 * given()-- content type,Authorization,Query params ,Path params,cookies,headers ,body
	when(). --request type
	then()-- validations(status code,headers,cookies,response body,extract response)
	
 */
public class HttpRequests {
	
	public String token;
	public String specialdateId;
	
	@Test(priority=1)
	public void tokenGeneration() {
		//Response response=RestAssured.
		
		Response response=RestAssured.given().relaxedHTTPSValidation()
				.log().all().header("Content-Type" ,"application/x-www-form-urlencoded")
			.formParam("grant_type","client_credentials")
			.formParam("client_id", "6b52baeb27b04e1f9923873deb7643cb")
			.formParam("client_secret", "5ccf96040e9e4f7891c8d2b43def16a1").
			
		when()
			.post("https://accounts.sf-stg.com/v1/oauth2");
		/*
		 * . then().log().all() .statusCode(200).extract().response().asString();
		 * 
		 * JsonPath js=new JsonPath(response); token=js.getString("access_token");
		 */	
		/*
		 * if(response.statusCode()!=200) { throw new
		 * RuntimeException("Token Generation failed : " +response.asString()); }
		 */
		//JsonPath js=new JsonPath(response);
		 token=response.jsonPath().getString("access_token");
		 
		System.out.println(token);
		
			
	}
	
	@Test(priority=2)
	public void createSpecialDate() {
		
		
		HashMap<String, String> data=new HashMap();
		
		data.put("month", "12");
		data.put("text", "Rest assured");
		data.put("dayOfMonth", "05");
		data.put("context","/hp/sf/sf-us/snapfish-us");
		data.put("accountId","sf-stg.com-5907372060");
		
		
		
		
		Response response=RestAssured.given().log().all().header("Content-Type","application/json")
		        .header("Authorization" ,"OAuth " +token)
		        .queryParam("action","single")
		        .queryParam("accountId", "sf-stg.com-5907372060")
		        .body(data)
		      .when().post("https://projects.sf-stg.com/v1/specialdate");
		
		      //.then().log().all().statusCode(201);
		
		specialdateId=response.jsonPath().getString("_id");
		 
		System.out.println(specialdateId);

	}
	
	
	@Test(priority=3)
	public void getSpecialdateId() {
		given().log().all().header("Content-Type","application/json")
        .header("Authorization" ,"OAuth " +token)
        .queryParam("accountId", "sf-stg.com-5907372060")
        
      .when().get("https://projects.sf-stg.com/v1/specialdate/"+specialdateId)
      .then().log().all().statusCode(200);
	}
	
	
	@Test(priority=4)
	public void deleteSpecialDate() {
		given().log().all().header("Content-Type","application/json")
        .header("Authorization" ,"OAuth " +token)	
        .queryParam("accountId", "sf-stg.com-5907372060")
        
      .when().delete("https://projects.sf-stg.com/v1/specialdate/"+specialdateId)
      .then().log().all().statusCode(204);
	}
	
	

}
