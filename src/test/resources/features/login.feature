Feature: Login Functionality

  Scenario Outline: Login with multiple users
    Given user is on login page
    Then login page should be displayed with title
    When user enters username "<username>"
    And user enters password
    And user clicks login button
    Then user should be redirected to home page

    Examples:
      | username               |
      | standard_user          |
      | problem_user           |
      | performance_glitch_user|
      | error_user             |
      | visual_user            |