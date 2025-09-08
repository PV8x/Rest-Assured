Feature: Get User Profile
    Scenario: Get user profile
      Given I have a valid access token
      When I send a GET request to user profile endpoint with token
      Then I should see status code 200
      And the response should contain user info