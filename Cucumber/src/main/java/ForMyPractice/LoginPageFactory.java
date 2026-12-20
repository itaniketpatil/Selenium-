package ForMyPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {

	WebDriver driver;
	
	public LoginPageFactory (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="userName")
	WebElement username;
	
	@FindBy(name="password")
	WebElement pass;
	
	public void enterusername(String usname)
	{
		username.sendKeys(usname);
	}
	
	public void enterpass(String passs)
	{
		pass.sendKeys(passs);
	}
	
	
	
	
	
	
}
