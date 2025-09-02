package day1;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.Pojo_postRequest;

public class WaystoPostRequestBody {
	
	
	public String token;
	public String specialdateId;
	
	@Test(priority=1)
	public void tokenGeneration() {
		//Response response=RestAssured
		
		Response response=given().relaxedHTTPSValidation()
				.log().all().header("Content-Type" ,"application/x-www-form-urlencoded")
			.formParam("grant_type","client_credentials")
			.formParam("client_id", "6b52baeb27b04e1f9923873deb7643cb")
			.formParam("client_secret", "5ccf96040e9e4f7891c8d2b43def16a1").
		when()
			.post("https://accounts.sf-stg.com/v1/oauth2");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		
		 token=response.jsonPath().get("access_token").toString();
		 
		System.out.println(token);
		
			
	}
	
	/*
	 * @Test(priority=2) public void createSpecialDate() {
	 * 
	 * //approach 1 using HashMap
	 * 
	 * HashMap<String, String> data=new HashMap();
	 * 
	 * data.put("month", "12"); data.put("text", "Rest assured");
	 * data.put("dayOfMonth", "05"); data.put("context","/hp/sf/sf-us/snapfish-us");
	 * data.put("accountId","sf-stg.com-5907372060");
	 * 
	 * Response response=RestAssured.given().log().all().header("Content-Type",
	 * "application/json") .header("Authorization" ,"OAuth " +token)
	 * .queryParam("action","single") .queryParam("accountId",
	 * "sf-stg.com-5907372060") .body(data)
	 * .when().post("https://projects.sf-stg.com/v1/specialdate");
	 * 
	 * //.then().log().all().statusCode(201);
	 * 
	 * specialdateId=response.jsonPath().getString("_id");
	 * 
	 * System.out.println(specialdateId);
	 * 
	 * }
	 */	
	
	/*
	 * @Test(priority=2) public void createSpecialDate() {
	 * 
	 * //approach 1 using JSONObject Org.json
	 * 
	 * JSONObject data=new JSONObject();
	 * 
	 * data.put("month", "12"); data.put("text", "Rest assured");
	 * data.put("dayOfMonth", "05"); data.put("context","/hp/sf/sf-us/snapfish-us");
	 * data.put("accountId","sf-stg.com-5907372060");
	 * 
	 * Response response=RestAssured.given().log().all()
	 * .header("Content-Type","application/json") .header("Authorization" ,"OAuth "
	 * +token) .queryParam("action","single") .queryParam("accountId",
	 * "sf-stg.com-5907372060") .body(data.toString())
	 * .when().post("https://projects.sf-stg.com/v1/specialdate");
	 * 
	 * //.then().log().all().statusCode(201);
	 * 
	 * specialdateId=response.jsonPath().getString("_id");
	 * 
	 * System.out.println(specialdateId);
	 * 
	 * }
	 * 
	 */
	
	
	
	
	  @Test(priority=2) public void createSpecialDate() throws JsonProcessingException {
	  
	  //Using POJO classes 
		  Pojo_postRequest data=new Pojo_postRequest();
	  data.setMonth(12); 
	  data.setText("Pojo"); 
	  data.setDayOfMonth(06);
	  data.setContext("/hp/sf/sf-us/snapfish-us");
	  data.setAccountId("sf-stg.com-5907372060");
	  
	  ObjectMapper objMapper=new ObjectMapper();
	  String jsondata=objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
	  
	  System.out.println(jsondata);
		/*
		 * Response response=RestAssured.given().log().all() //
		 * .header("Content-Type","application/json") .header("Authorization" ,"OAuth "
		 * +token) .queryParam("action","single")
		 * .queryParam("accountId","sf-stg.com-5907372060") .body(data)
		 * .when().post("https://projects.sf-stg.com/v1/specialdate");
		 * 
		 * //.then().log().all().statusCode(201);
		 * 
		 * specialdateId=response.jsonPath().getString("_id");
		 * 
		 * System.out.println(specialdateId);
		 */
	  
	  }
	 
	
	
	/*
	 * @Test(priority=2) public void createSpecialDate() throws
	 * FileNotFoundException { //using external File
	 * 
	 * File f=new File(".//body.json"); FileReader fr=new FileReader(f); //to open
	 * the file JSONTokener jt=new JSONTokener(fr); //to convert
	 * 
	 * JSONObject data=new JSONObject(jt);
	 * 
	 * 
	 * 
	 * Response response=RestAssured.given().log().all()
	 * .header("Content-Type","application/json") .header("Authorization" ,"OAuth "
	 * +token) .queryParam("action","single")
	 * .queryParam("accountId","sf-stg.com-5907372060") .body(data.toString())
	 * .when().post("https://projects.sf-stg.com/v1/specialdate");
	 * 
	 * //.then().log().all().statusCode(201);
	 * 
	 * specialdateId=response.jsonPath().getString("_id");
	 * 
	 * System.out.println(specialdateId);
	 * 
	 * }
	 */
	@Test(priority=3,dependsOnMethods= {"createSpecialDate"})
	public void getSpecialdateId() {
		Response resp=given().log().all().header("Content-Type","application/json")
        .header("Authorization" ,"OAuth " +token)
        .queryParam("accountId", "sf-stg.com-5907372060")
        
      .when().get("https://projects.sf-stg.com/v1/specialdate/"+specialdateId);
		
		Assert.assertEquals(resp.getStatusCode(),200);
		Assert.assertEquals(resp.header("Content-Encoding"), "gzip");
      
		//.then().log().all().statusCode(200);
	}
	
	
	@Test(priority=4,dependsOnMethods= {"createSpecialDate"})
	public void deleteSpecialDate() {
		given().log().all().header("Content-Type","application/json")
        .header("Authorization" ,"OAuth " +token)	
        .queryParam("accountId", "sf-stg.com-5907372060")
        
      .when().delete("https://projects.sf-stg.com/v1/specialdate/"+specialdateId)
      .then().log().cookies().statusCode(204);
	}
	

}
