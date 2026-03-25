Feature: E2E Purchase Flow - Cart & Checkout

  Scenario: Test Case 6 - Valid Login and Purchase Product
    Given user is on login page
    Then login page should be displayed with title
    When user enters username validUsername
    And user enters password
    And user clicks login button
    Then user should be redirected to home page
    And user lists all products
    And user adds any product to cart
    And user proceeds to checkout
    And user completes the checkout process
    And user places the order
    Then user should see order success message
    And user verifies order status
    And user logs out successfully