package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import testlogic.UserProfileTestLogic;

import java.io.IOException;

public class GetUserProfile {
    private final UserProfileTestLogic userProfileTestLogic = new UserProfileTestLogic();

    @Given("I have a valid access token")
    public void iHaveAValidAccessToken() {
        userProfileTestLogic.checkAccessTokenNotNull();
    }

    @When("I send a GET request to user profile endpoint with token")
    public void iSendAGETRequestToUserProfileEndpointWithToken() throws IOException {
        userProfileTestLogic.callUserProfileGETAPI();
    }

    @And("the response should contain user info")
    public void theResponseShouldContainUserInfo() throws IOException {
        userProfileTestLogic.verifyUserProfileResponse();
    }

    @Then("I should see status code {int}")
    public void iShouldSeeStatusCode(int responseStatusCode) {
        userProfileTestLogic.verifyResponseStatusCode(responseStatusCode);
    }
}
