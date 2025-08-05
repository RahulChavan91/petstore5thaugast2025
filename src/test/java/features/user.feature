Feature: Validate User API's

  Scenario: Create a new user
    Given I have a user with id <id> and usename "<username>" 
    When I send a POST request to create the user
    Then the response status code should be 200

     Examples:
      | id     | username|
      | 101    | RC101 |
     
     
Scenario: Get user by username
    Given the user with username "testuser" exists
    When I send a GET request to retrieve the user
    Then the response status code should be 200
    And the response should contain username "testuser"
     