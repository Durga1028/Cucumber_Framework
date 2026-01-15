@tag
Feature: Login Functionality Feature
In order to ensure Login Functionality works,
I want to run the cucumber test to verify it is working
@LoginwithValid
Scenario: Login Functionality
Given user navigates url "http://orangehrm.qedgetech.com/" in a browser
Then verify login button displayed
When enter user as "Admin"
And enter password as "Qedge123!@#"
When i click login button
Then i verify url contains dashboard text
When i close browser
@Multipledata
Scenario Outline: Multiple data login functionality
Given user navigates url "http://orangehrm.qedgetech.com/" in a browser
Then verify login button displayed
When enter user as "<username>"
And enter password as "<password>"
When i click login button
Then i verify url contains dashboard text
When i close browser
Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|Qedge123|
|Test|Qedge123!@#|
||Qedge123!@#|
|Admin||
|Admin|Qedge123!@#|
|||
|Admin|Qedge123!@#|
