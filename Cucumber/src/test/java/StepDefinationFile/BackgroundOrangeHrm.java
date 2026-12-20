package StepDefinationFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BackgroundOrangeHrm {

	WebDriver driver;
	
	

@Given("open the orangehrm page")
public void open_the_orangehrm_page() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    driver = new ChromeDriver();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    Thread.sleep(3000);
}

@When("enter emailid and password")
public void enter_emailid_and_password() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("username")).sendKeys("Admin");
    driver.findElement(By.name("password")).sendKeys("admin123");
    Thread.sleep(2000);
}

@When("clicks on login button")
public void clicks_on_login_button() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.className("oxd-button")).click();
    Thread.sleep(2000);
}

@Then("navigates to home page")
public void navigates_to_home_page() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("login successfully");
    Thread.sleep(3000);
}

@When("click on PIM option")
public void click_on_pim_option() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    Thread.sleep(2000);
    driver.findElement(By.xpath("(//span[@class=\"oxd-text oxd-text--span oxd-main-menu-item--name\"])[2]")).click();
    Thread.sleep(2000);
}

@When("click on add button there")
public void click_on_add_button_there() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();
    Thread.sleep(2000);
}

@Then("automate the required mendatory fields")
public void automate_the_required_mendatory_fields() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.name("firstName")).sendKeys("aniket");
    driver.findElement(By.name("middleName")).sendKeys(" g ");
    driver.findElement(By.name("lastName")).sendKeys("patil");
    Thread.sleep(2000);
    driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")).click();
    Thread.sleep(2000);
}

@When("click on dashboard button")
public void click_on_dashboard_button() {
    // Write code here that turns the phrase above into concrete actions
    driver.findElement(By.xpath("(//span[@class=\"oxd-text oxd-text--span oxd-main-menu-item--name\"])[8]")).click();
}

@Then("checks quicks panel is displyed or panel")
public void checks_quicks_panel_is_displyed_or_panel() throws InterruptedException {
   WebElement qp = driver.findElement(By.xpath("(//div[@class=\"oxd-sheet oxd-sheet--rounded oxd-sheet--white orangehrm-dashboard-widget\"])[3]"));
   Thread.sleep(2000);
   if(qp.isDisplayed())
    	
    {
    	System.out.println(qp.getText()  + "is displayed successfully");
    }
    else
    {
    	System.out.println("not is not displayed");
    }
}


}
