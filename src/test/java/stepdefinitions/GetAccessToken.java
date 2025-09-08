package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import testlogic.AccessTokenTestLogic;

import java.io.IOException;

public class GetAccessToken {

    private final AccessTokenTestLogic accessTokenTestLogic = new AccessTokenTestLogic();

    @Given("I have valid email and password")
    public void iHaveValidEmailAndPassword() throws IOException {
        accessTokenTestLogic.inputEmailPassword();
    }

    @When("I send a POST request to the login endpoint")
    public void iSendAPOSTRequestToTheLoginEndpoint() throws IOException {
        accessTokenTestLogic.loginWithValidEmailPassword();
    }

    @Then("I should receive status code {int}")
    public void iShouldReceiveStatusCode(int responseStatusCode) {
        accessTokenTestLogic.verifyResponseStatusCode(responseStatusCode);
    }

    @And("the response should contain a token")
    public void theResponseShouldContainAToken() {
        accessTokenTestLogic.getAccessToken();
        accessTokenTestLogic.verifyAccessToken();
    }
}
