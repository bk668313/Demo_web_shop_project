package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPage extends BasePage{
	
	WebDriver driver;
	
	public LogoutPage(WebDriver driver)
	{
		super(driver);
	}
	
	   @FindBy(xpath="//a[normalize-space()='Log out']")
       WebElement lnkLogout;
	   
	   
	   public void CheckLogout()
	   {
		   lnkLogout.click();
	   }
       
	
	
	

}
