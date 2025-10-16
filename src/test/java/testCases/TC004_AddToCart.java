package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.ComputersPage;
import pageObject.DesktopsPage;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.ProductDetailPage;
import pageObject.ShoppingCartPage;
import testBase.BaseClass;

public class TC004_AddToCart  extends BaseClass{
	
	@Test(groups="sanity")
	public void verify_Addtocart()
	{
		logger.info("*******starting TC004_AddToCart*******************");
		
		HomePage hp=new HomePage(driver);
		hp.ClickLogin();
		
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.ClickLogin();
		
		
		ComputersPage cp=new ComputersPage(driver);
		cp.clickDesktop();
		
		DesktopsPage dp= new DesktopsPage(driver);
		dp.sortByNameAToZ();
		dp.clickFirstProduct();
		
		ProductDetailPage prDe= new ProductDetailPage(driver);
		prDe.selectProcess();
		prDe.SelectRam();
		prDe.selectHDD();
		prDe.selectSoftware();
		prDe.addToCart();
		
		String sucessmsg=prDe.getConfirmMessage();
		Assert.assertTrue(sucessmsg.contains("The product has been added to your"));
		
		ShoppingCartPage sc=new ShoppingCartPage(driver);
		sc.opencart();
		sc.getProductName();
		
		logger.info("*****Finish TC004_AddToCart*******");
		
		
		
		
		
		
		
		
		
		
		
	}
	

}
