Feature: Register new user
  @Register
  Scenario: Register a new user on the registration page using correct input data
    Given I landed on the Ecommerce page
    When I click on the Register here link and fill out all fields with correct information
    Then a new account will be created successfully
    And I can successfully log into my account
