package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest {

    @Test
    public void testGetUsers() {

        Response response = RestAssured.get("https://jsonplaceholder.typicode.com/users/1");


        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println(response.getBody().asString());

        Assert.assertEquals(response.getStatusCode(), 200);
    }

}
