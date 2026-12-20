package ForMyPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	
	WebDriver driver;
	
	public LoginPage (WebDriver driver)
	{
		this.driver=driver;
	}
	
	By username=By.name("userName");
	By pass=By.name("password");
	By login=By.name("submit");
	
	
	public void enterusername(String uname)
	{
		driver.findElement(username).sendKeys(uname);
	}
	
	public void enterpassword(String pswd)
	{
		driver.findElement(pass).sendKeys(pswd);
	}
	
	public void submitbutton()
	{
		driver.findElement(login).click();
	}
	

	
	
	
	
	
}
