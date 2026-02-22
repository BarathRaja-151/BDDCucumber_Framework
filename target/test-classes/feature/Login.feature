 Feature: Login functionality check for orangehrm page
 
 @sanity
 Scenario: Login with orange hrm page using valid credentials
 
 Given user having an existing account
 
 When user enter the username
 
 And user enter the password
 
 And user click the login button
 
 Then user on the login page
 
 