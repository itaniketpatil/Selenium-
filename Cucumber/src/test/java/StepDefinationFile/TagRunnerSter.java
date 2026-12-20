package StepDefinationFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TagRunnerSter {

	WebDriver driver;
	
	

@Given("user open the chrome browser")
public void user_open_the_chrome_browser() {
    // Write code here that turns the phrase above into concrete actions
    driver = new ChromeDriver();
    driver.get("https://demo.guru99.com/test/newtours");
}

@When("fill the username and password")
public void fill_the_username_and_password() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("userName")).sendKeys("abcde");
    driver.findElement(By.name("password")).sendKeys("abc@de");
}

@When("click on sign in button")
public void click_on_sign_in_button() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("submit")).click();
}

@Then("close the new tour website")
public void close_the_new_tour_website() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	Thread.sleep(3000);
    driver.close();
}

@Given("user open the chrome Browser for register")
public void user_open_the_chrome_browser_for_register() {
    // Write code here that turns the phrase above into concrete actions
	driver=new ChromeDriver();
    driver.get("https://demo.guru99.com/test/newtours/register.php");
}

@When("fill the first name and last name")
public void fill_the_first_name_and_last_name() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("firstName")).sendKeys("abcde");
    driver.findElement(By.name("lastName")).sendKeys("defgh");
}

@When("click on register button")
public void click_on_register_button() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("submit")).click();
}

@Then("close the new tours webpage")
public void close_the_new_tours_webpage() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	Thread.sleep(3000);
    driver.close();
}

	
	
	
	
	
	
	
}
