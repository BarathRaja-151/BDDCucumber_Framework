Feature: Login functionality check for facebook login page



Scenario Outline: Login with facebook login page using valid credentials

Given user is on facebook login page

When user enter the username "bharath" for facebook login page

And user enter the password "karthick" for facebook login page

And user clicks the login button in facebook login page

Then user should be in the facebook home page