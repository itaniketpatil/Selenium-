package POMEx;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {


	WebDriver driver;
	
	public LoginPage (WebDriver driver)
	{
		this.driver=driver;
	}
	
	By username=By.id("user-name");
	By pass=By.id("password");
	By loginbtn=By.id("login-button");
	
	public void entertheusername(String uname)
	{
		driver.findElement(username).sendKeys(uname);
	}
	
	public void enterthepass(String password)
	{
		driver.findElement(pass).sendKeys(password);
	}
	
	public void clicklogin()
	{
		driver.findElement(loginbtn).click();
	}
	
			
}

	

