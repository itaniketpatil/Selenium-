package ExtentReport;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class OrangeHrmLogin   extends OrangeHrmExtentReport {
	
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
	public void setupReport()
	{
		extent = OrangeHrmExtentReport.getReportInstance();
	}

	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginTest()
	{
		driver.manage().timeouts().implicitlyWait(600,TimeUnit.SECONDS);
		
		test = extent.createTest("OrangeHRM Login Test");
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("Open OrangeHRM URL");
		
		driver.findElement(By.name("username")).sendKeys("admin");
		test.info("Entered Username");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
		test.info("Entered Password");
		
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        test.info("clicked Login");
        
        String Expected = "PIM";
        String actual = driver.findElement(By.linkText("PIM")).getText();
        
        if (actual.equals(Expected))
        {
        	test.pass("Login Succesfull");
        }
        else
        {
        	test.fail("Login Failed");
        }
        
	}
	
	@AfterMethod 
	public void tearDown()
	{
		driver.quit();
	}
	
	@AfterSuite
	public void flushReport()
	{
		extent.flush();
	}
	
	
	
	
	
	
	
	
	
	
	
}
