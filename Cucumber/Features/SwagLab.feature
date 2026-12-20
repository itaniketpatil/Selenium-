Feature:
verify the swaglab website login functionality

Scenario:
verify the login of swaglab

Given open the chrome Browser
And   lunch the swaglab website

When enter the username "standard_user"
And  enter the password "secret_sauce"
And  click on login button

And add one product

And  browser is close
 