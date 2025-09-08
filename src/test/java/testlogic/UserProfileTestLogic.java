package testlogic;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import utilities.AccessTokenStore;
import utilities.ConfigReader;

import java.io.IOException;

public class UserProfileTestLogic {
    private Response response;

    public UserProfileTestLogic() {
    }

    public void checkAccessTokenNotNull(){
        Assert.assertNotNull(AccessTokenStore.accessToken);
    }

    public void callUserProfileGETAPI() throws IOException {
        response = RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + AccessTokenStore.accessToken)
                .when()
                .get(ConfigReader.getKey("baseUrl")+ConfigReader.getKey("authProfile"));
        response.then().log().all();
    }

    public void verifyUserProfileResponse() throws IOException {
        Assert.assertNotNull("Product response is null", response.getBody());
        String actualEmail = response.jsonPath().getString("email");
        Assert.assertEquals(ConfigReader.getKey("email"),actualEmail);
    }

    public void verifyResponseStatusCode(int responseStatusCode){
        Assert.assertNotNull("Response is null", response);
        Assert.assertEquals("Unexpected status code", responseStatusCode,response.getStatusCode());
    }
}
