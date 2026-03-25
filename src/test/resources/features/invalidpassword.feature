Feature: Invalid password Functionality

  Scenario: Login with invalid password
    Given user is on login page
    Then login page should be displayed with title
    When user enters username validUsername
    And user enters invalid password from config
    And user clicks login button
    Then error message should be displayed
    And user should remain on login page