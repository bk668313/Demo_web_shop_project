package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class DesktopsPage extends BasePage{
	
WebDriver driver;
	
	public DesktopsPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
	}
	
	
	By sortByDropdown = By.id("products-orderby");
	
	@FindBy(xpath="(//h2[@class='product-title']/a)[1]")
	WebElement firstProduct;

	
	
	public void sortByNameAToZ()
	{
		Select sortSelect=new Select(driver.findElement(sortByDropdown));
		sortSelect.selectByIndex(1);
	}
	
	public void clickFirstProduct()
	{
		firstProduct.click();
	}
	

}
