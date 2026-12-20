Feature:


@smoke
Scenario:
verify new tours

Given user open the chrome browser 
When fill the username and password 
And click on sign in button
Then close the new tour website 

@regression
Scenario:
check the register
Given user open the chrome Browser for register 
When fill the first name and last name 
And click on register button 
Then close the new tours webpage
