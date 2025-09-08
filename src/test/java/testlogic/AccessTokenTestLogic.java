package testlogic;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import utilities.AccessTokenStore;
import utilities.ConfigReader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AccessTokenTestLogic {
    private String email;
    private String password;
    private Response response;
    private String accessToken;

    public AccessTokenTestLogic(){

    }

    public void inputEmailPassword() throws IOException {
        this.email = ConfigReader.getKey("email");
        this.password = ConfigReader.getKey("password");
        System.out.println(ConfigReader.loadYaml().getEmail());
        System.out.println(ConfigReader.loadYaml().getPassword());
        System.out.println(ConfigReader.loadYaml().getBaseURL());
    }

    public void loginWithValidEmailPassword() throws IOException {
//        JSONObject requestBody = new JSONObject();
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", password);
        String baseUrl = ConfigReader.getKey("baseUrl");
        String authUrl = ConfigReader.getKey("authUrl");
        response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post(baseUrl+authUrl);
        response.then().log().all();
    }

    public void verifyResponseStatusCode(int responseStatusCode){
        Assert.assertNotNull("Response is null", response);
        Assert.assertEquals("Unexpected status code", responseStatusCode,response.getStatusCode());
    }

    public String getAccessToken(){
        if (response == null) {
            throw new IllegalStateException("Response is null. Cannot extract token.");
        }
        this.accessToken = response.jsonPath().getString("access_token").toString();
        if (accessToken.isEmpty()) {
            throw new AssertionError("Failed to extract access_token from response");
        }
        AccessTokenStore.accessToken = this.accessToken;
        return accessToken;
    }

    public String getStoredAccessToken() {
        return AccessTokenStore.accessToken = this.accessToken;
    }

    public void verifyAccessToken(){
        Assert.assertNotNull("Token is null", accessToken);
        Assert.assertFalse("Token is empty", accessToken.isEmpty());
    }
}
