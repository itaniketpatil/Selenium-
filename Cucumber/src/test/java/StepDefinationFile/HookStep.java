package StepDefinationFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HookStep {

	
	WebDriver driver;
	
	@Before (value="@smoke", order=1)
	public void openBrowser()
	{
		System.out.println("browser open sucessfully");
		driver=new ChromeDriver();
	}
	
	@Before  (order=2)
	public void Step1()
	{
		System.out.println("enter step 2");
	}
	
	@BeforeStep
	public void beforeStepMethod()
	{
		System.out.println("enter the befor step method");
	}
	
	@AfterStep
	public void afterStepMethod()
	{
		System.out.println("enter the after step method");
	}
	
	@After
	public void close() throws InterruptedException
	{
		Thread.sleep(2000);
		System.out.println("close browser sucessfully");
	}

	
@Given("user is on login page")
public void user_is_on_login_page() {
    // Write code here that turns the phrase above into concrete actions
    driver.get("https://parabank.parasoft.com/parabank/index.htm");
}

@When("user inter the valid username and password")
public void user_inter_the_valid_username_and_password() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("username")).sendKeys("admin");
    driver.findElement(By.name("password")).sendKeys("12345");
}

@When("user click on the login button")
public void user_click_on_the_login_button() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
}

@Then("user is navigated to the home page")
public void user_is_navigated_to_the_home_page() {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("Login Sucessfully");
}
}
