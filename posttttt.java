package Testing_API;

import java.io.IOException;

import io.restassured.RestAssured;
import io.restassured.response.Response;



public class posttttt {
	
	public void m1() throws IOException
	{
		
		String baseUI="http://localhost:3000";
		int empid=3;
		String endpoint="/Employee_Data"+empid;
		RestAssured.baseURI=endpoint;
	    Response del=  RestAssured.given().delete(endpoint);
	    System.out.println(del.body().asString());
	    System.out.println(del.getStatusCode());
		
		
			
	}

}
