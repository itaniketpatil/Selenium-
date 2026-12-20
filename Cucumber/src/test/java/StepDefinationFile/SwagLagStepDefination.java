package StepDefinationFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SwagLagStepDefination {

	WebDriver driver;

@Given("open the chrome Browser")
public void open_the_chrome_browser() {
    // Write code here that turns the phrase above into concrete actions
	driver = new ChromeDriver();
}


@Given("lunch the swaglab website")
public void lunch_the_swaglab_website() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(2000);
}

@When("enter the username {string}")
public void enter_the_username(String string) {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
}

@When("enter the password {string}")
public void enter_the_password(String string) {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
}

@When("click on login button")
public void click_on_login_button() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.id("login-button")).click();
	Thread.sleep(2000);
}

@When("add one product")
public void add_one_product() {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    }

@Then("browser is close")
public void browser_is_close() {
    // Write code here that turns the phrase above into concrete actions
	driver.close();
}	
}
