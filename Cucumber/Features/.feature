Feature:
validate the multiple user input for login of Swaglab website

Scenario:
validate thr multiple date set login functionality for swaglab website

Given Open the chrome browser for swaglab website
When open the swaglab website with the valid url "https://www.saucedemo.com/"
And enter the valid username <username> enter the valid password <password>
And click on login button for validation cd m 
Then user close the swaglab browser 


Examples:
|username|    |password|
|standard_user|   |secret_sauce|
|locked_out_user| |secret_sauce|
|problem_user|   |secret_sauce|

