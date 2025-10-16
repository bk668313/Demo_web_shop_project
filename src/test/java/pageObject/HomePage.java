package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	   WebElement lnkRegister;
	
	@FindBy(xpath="//a[normalize-space()='Log in']")
	WebElement lnklogin;
	
	//action
	
	public void ClickRegister()
	{
		lnkRegister.click();
	}
	
	public void ClickLogin()
	{
		lnklogin.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
