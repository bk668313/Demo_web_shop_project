package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {
	
WebDriver driver;
	
	public ProductDetailPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
	}
	
	@FindBy(xpath="//label[contains(text(),'Medium')]")
	WebElement linkMedium;
	
	@FindBy(xpath="//label[contains(text(),'8 GB')]")
	WebElement linkram;
	
	@FindBy(xpath="//label[normalize-space()='320 GB']")
	
	WebElement linkHDD;
	
	@FindBy(xpath="//label[contains(text(),'Image Viever')]")
	
	WebElement lnkSoftware;
	
	@FindBy(xpath="//input[@id='add-to-cart-button-72']")
	   WebElement clickAddtoCart;
	
	@FindBy(xpath="//p[@class='content']")
	
	WebElement msgConfirm;
	
	
	
	
	public void selectProcess()
	{
		linkMedium.click();
	}
	
	public void SelectRam()
	{
		linkram.click();
	}
	
	
	public void selectHDD()
	{
		linkHDD.click();
	}
	
	public void selectSoftware()
	{
		lnkSoftware.click();
	}
	
	public void addToCart()
	{
		clickAddtoCart.click();
	}
	
	
	public String getConfirmMessage()
	
	{
		try
		{
			return(msgConfirm.getText());
		}catch(Exception e)
		{
			return(e.getMessage());
		}
		
	}

}
