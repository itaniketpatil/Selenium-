Feature:
validate the multiple user input for login of swaglab website 

Scenario:op
validate the multiple data set login functionally for swaglab website 

Given open the chrome Browser for swaglab website 
When open the swaglab website with valid url "https://www.saucedemo.com/"
And enter the valid username <username> enter the valid password <password>
And click on the login button for validation 

Then user close the swaglab browser 


Examples:
|username|   |password|
|standard_user|  |secret_sauce|
|locked_out_user|  |secret_sauce|
|problem_user|	|secret_sauce|

