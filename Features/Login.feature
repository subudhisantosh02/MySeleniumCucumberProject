Feature: LogIn

@sanity
Scenario: Successful Login with valid credentials
Given User launch the Chrome Browser
When User open URL "https://admin-demo.nopcommerce.com/login"
And User enters email as "admin@yourstore.com" and password as "admin"
And click on Login
Then Page Title should be "Dashboard / nopCommerce administration"
When User click on Logout link
Then Page Title should be "nopCommerce demo store. Login"
And close Browser

@regression
Scenario Outline: LogIn Data Driven
Given User launch the Chrome Browser
When User open URL "https://admin-demo.nopcommerce.com/login"
And User enters email as "<email>" and password as "<password>"
And click on Login
Then Page Title should be "Dashboard / nopCommerce administration"
When User click on Logout link
Then Page Title should be "nopCommerce demo store. Login"
And close Browser

Examples:
    | email | password |
    | admin@yourstore.com | admin |
    | admin1@yourstore.com | admin123 |

