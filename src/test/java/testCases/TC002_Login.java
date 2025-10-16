package testCases;

import org.testng.annotations.Test;

import junit.framework.Assert;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;


public class TC002_Login extends BaseClass {
	
	@Test(groups="sanity")
	public void verify_login()
	{
		logger.info("*********Starting TC002_Login ***********");
		try
		{
		
		HomePage hp=new HomePage(driver);
		hp.ClickLogin();
		
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.ClickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExist();
		
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("*********Finish TC002_Login ***********");
		
		
		
		
		
	}
	

}
