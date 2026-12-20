package StepDefinationFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SwaglabMultipledata {

 
	WebDriver driver;
	
	
@Given("open the chrome Browser for swaglab website")
public void open_the_chrome_browser_for_swaglab_website() {
    // Write code here that turns the phrase above into concrete actions
    driver=new ChromeDriver();
    
}

@When("open the swaglab website with valid url {string}")
public void open_the_swaglab_website_with_valid_url(String url) {
    // Write code here that turns the phrase above into concrete actions
    driver.get(url);
}

@When("^enter the valid username (.*) enter the valid password(.*)$")
public void enter_the_valid_username_standard_user_enterl_the_valid_password_secret_sauce(String username, String password) {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.id("user-name")).sendKeys(username);
    driver.findElement(By.id("password")).sendKeys(password);
}

@When("click on the login button for validation")
public void click_on_the_login_button_for_validation() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.id("login-button")).click();
}

@Then("user close the swaglab browser")
public void user_close_the_swaglab_browser() {
    // Write code here that turns the phrase above into concrete actions
    driver.close();
}
//
//@When("enter the valid username locked_out_user enterl the valid password secret_sauce")
//public void enter_the_valid_username_locked_out_user_enterl_the_valid_password_secret_sauce() {
//    // Write code here that turns the phrase above into concrete actions
//    
//}
//
//@When("enter the valid username problem_user enterl the valid password secret_sauce")
//public void enter_the_valid_username_problem_user_enterl_the_valid_password_secret_sauce() {
//    // Write code here that turns the phrase above into concrete actions
//    
//}
//
//	
	
	
	
	
}
