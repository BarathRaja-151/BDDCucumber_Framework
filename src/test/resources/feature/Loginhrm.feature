Feature: Login functionality check for orangeloginpagehrm

Scenario: Login with orangeloginpagehrm using valid credentials

Given user is on orange login page hrm

When user enter the username "Admin" for orange login page hrm

And user enter the password "admin123" for orange login page hrm

And user clicks the login button in orange login page hrm

Then user should be in the orange home page hrm









Scenario Outline: Login with orangeloginpagehrm using valid credentials

Given user is on orange login page hrm

When user enter the username "<username>" for orange login page hrm

And user enter the password "<password>" for orange login page hrm

And user clicks the login button in orange login page hrm

Then user should be in the orange home page hrm



Examples:
|username|password|
|Barath|raja@123|
|Karthi|karthi@123|
|Raj|raj@456|
 
