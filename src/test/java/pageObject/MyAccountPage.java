package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	
WebDriver driver;
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	   @FindBy(xpath="//img[@alt='Tricentis Demo Web Shop']")
       WebElement msgHeading;
	   
	   
	   @FindBy(xpath="//a[normalize-space()='Log out']")
       WebElement lnkLogout;
	   
	   public boolean isMyAccountPageExist()
	   {
		   try
		   {
		  return(msgHeading.isDisplayed());
		   
	   }
		   catch(Exception e)
		   {
			   return false;
		   }

}
	   
	   public void CheckLogout()
	   {
		   lnkLogout.click();
	   }
}