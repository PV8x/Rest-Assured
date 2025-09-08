Feature: Login with POST API
  Scenario: Verify that user can login successfully with valid credentials
    Given I have valid email and password
    When I send a POST request to the login endpoint
    Then I should receive status code 201
    And the response should contain a token
