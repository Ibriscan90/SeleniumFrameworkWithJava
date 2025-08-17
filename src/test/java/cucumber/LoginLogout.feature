Feature: Check login and logout feature on website
  Background:
    Given I landed on the Ecommerce page
  @Regression
  Scenario Outline: Login and logout from product catalogue page
    Given Logged in with <email> and <password>
    When the product page is loaded the sign out button is visible
    And I click on the sign out button
    Then I will be redirected to the login page where email and password fields are empty
    And <logoutMessage> will be displayed

    Examples:
      |email            |password        |logoutMessage      |
      |ingridb@yahoo.com|Ingridbriscan.90|Logout Successfully|