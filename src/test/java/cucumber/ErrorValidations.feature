Feature: Error Validations

@ErrorValidations
Scenario Outline: Negative test of submitting an order
Given I landed on the Ecommerce page
When Logged in with <email> and <password>
Then <errorMessage> is displayed

Examples:
|email            |password        |errorMessage				|
|ingridb@yahoo.com|0000000000000000|Incorrect email or password.|