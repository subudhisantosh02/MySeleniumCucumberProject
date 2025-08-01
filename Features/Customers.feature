Feature: Customers

Background: Below are the common steps for each scenario
Given User launch the Chrome Browser
When User open URL "https://admin-demo.nopcommerce.com/login"
And User enters email as "admin@yourstore.com" and password as "admin"
And click on Login
Then User can view Dashboard


@sanity
Scenario: Add a new Customer
When User click on customers Menu
And click on custmers Menu Item
And click on Add new button
Then user can view Add new customer page
When user enter customer info
And click on Save button
Then user can view confirmation message "The new Customer has been added successfully."
And close Browser

@regression
Scenario: Search Customer by EMailID 
When User click on customers Menu 
And click on custmers Menu Item 
And Enter customer EMail
When Click on search button
Then User should found Email in the Search table
And close Browser

@regression
Scenario: Search Customer by Name
When User click on customers Menu 
And click on custmers Menu Item  
And Enter customer FirstName
And Enter customer LastName
When Click on search button
Then User should found Name in the Search table
And close Browser  