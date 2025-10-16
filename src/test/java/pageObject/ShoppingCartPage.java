package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage  extends BasePage{
	
WebDriver driver;
	
	public ShoppingCartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
	}
	
	
	@FindBy(xpath="//a[normalize-space()='shopping cart']")
	WebElement linkshcart;
	
	@FindBy(xpath="//p[@class='content']")
	WebElement linkProduct;
	
	
	
	public void opencart()
	{
		linkshcart.click();
	}
	
	
	public void getProductName()
	{
		linkProduct.getText();
	}

}
