Feature: Purchase order from Ecommerce Website


Background:
Given I landed on the Ecommerce page
@Regression
Scenario Outline: Positive test of submitting an order
Given Logged in with <email> and <password>
When I add the <productName> to cart
And checkout <productName> and submit the order
Then <confirmationMessage> is displayed on the confirmation page

Examples:
|email           |password        |productName|confirmationMessage    |
|ingridb@yahoo.com|Ingridbriscan.90|ZARA COAT 3|Thankyou for the order.|