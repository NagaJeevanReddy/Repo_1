Feature: Login Functionality

  Scenario: Check login is successful with valid credentials
    Given User is on login page
    When user enter valid username and password
    And click on login Button
    Then user is navigated to home page
    And close the browser