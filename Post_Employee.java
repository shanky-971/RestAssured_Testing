package Testing_API;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Post_Employee {

    @Test
    public void createEmployee() throws IOException {
        // Base URI and endpoint
        String baseURI = "http://localhost:3000";
        String endpoint = "/Employee_Data";
        RestAssured.baseURI = baseURI;

        // Path to the JSON file
        String filePath = "C:/Users/shpandey/Desktop/Demo_API/db.json";

        // Read JSON from file
        String requestBody = new String(Files.readAllBytes(Paths.get(filePath)));

        // Print the full endpoint
        System.out.println("Endpoint URL: " + baseURI + endpoint);

        // Send POST request
        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .post(endpoint);

        // Print response
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());

        // Print and assert status code
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        assert statusCode == 201 : "Expected status code 201 but got " + statusCode;
    }
}
