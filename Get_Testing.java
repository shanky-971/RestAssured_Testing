package Testing_API;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Get_Testing {
    
	@Test
    public void m1() {
       // RestAssured.baseURI ="http://localhost:3000";

        // Store the response
        Response response = RestAssured.get("/Employee_Data");

        // Print response body
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Print and assert status code
        System.out.println("Status Code: " + response.getStatusCode());
        assert response.getStatusCode() == 200 : "Status code is not 200!";
    }
}
