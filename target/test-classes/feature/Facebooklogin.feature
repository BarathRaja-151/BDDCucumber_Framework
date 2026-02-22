Feature: Login functionality check for facebook login page

Scenario: Login with facebook page using invalid credentials

Given user having an existing facebook account
 
 When user enter the username in facebook login page
 
 And user enter the password in facebook login page
 
 And user click the facebook login button
 
 Then user should be on the facebook error page
 