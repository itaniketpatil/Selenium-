package POMEx;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class LoginTestCase {


	WebDriver driver;
	
	@BeforeTest
	public void opernbrowser()
	{
		System.out.println("browser open");
		driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
	}
	
	@Test
	public void testcase() throws InterruptedException
	{
		LoginPage login=new LoginPage(driver);
		login.entertheusername("standard_user");
		
		login.enterthepass("secret_sauce");
		
		login.clicklogin();
		Thread.sleep(2000);
	}
	
	
	
}
