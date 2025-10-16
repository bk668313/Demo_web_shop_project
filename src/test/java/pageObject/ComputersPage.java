package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ComputersPage extends BasePage {
	
	WebDriver driver;
	
	public ComputersPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	
	
	@FindBy(xpath="//ul[@class='top-menu']//a[contains(text(),'Desktops')]")
	WebElement linkdesktop;
	
	public void clickDesktop()
	{
		linkdesktop.click();
	}

	 
	
	

}
