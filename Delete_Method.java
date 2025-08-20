package Testing_API;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Delete_Method {

    @Test
    public void deleteEmployee() {
        // Base URI
        RestAssured.baseURI = "http://localhost:3000";

        // Employee ID to delete (e.g., ID = 3)
        int employeeId = 3;

        // Full endpoint
        String endpoint = "/Employee_Data/" + employeeId;
        System.out.println("Deleting employee at: " + RestAssured.baseURI + endpoint);

        // Send DELETE request
        Response response = RestAssured
                .given()
                .delete(endpoint);

        // Print response
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Status code validation
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        assert statusCode == 200 || statusCode == 204 
            : "Expected status code 200 or 204 but got " + statusCode;
    }
}
