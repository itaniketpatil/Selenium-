package POMEx;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {

	

	WebDriver driver;
	
	public LoginPageFactory(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="user-name")
	WebElement username;
	

	@FindBy(id="password")
	WebElement password;
	
	public void enterusername(String uname)
	{
		username.sendKeys(uname);
	}
	
	public void enterpass(String pass)
	{
		username.sendKeys(pass);
	}
	
	
	
}

	

