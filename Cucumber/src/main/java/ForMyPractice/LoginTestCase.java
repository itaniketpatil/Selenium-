package ForMyPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTestCase {

	
	WebDriver driver;
	
	@BeforeTest
	public void openbrowser()
	{
	System.out.println("browser open");
	driver=new ChromeDriver();
	
	driver.get("https://demo.guru99.com/test/newtours/index.php");
	}
	
	@Test
	public void TestCase () throws InterruptedException
	{
		LoginPage login =new LoginPage(driver);
		login.enterusername("aniket");
		login.enterpassword("aniket@123");
		
		login.submitbutton();
		Thread.sleep(2000);
	}
	
	
}
