package testCases;

import org.testng.annotations.Test;

import junit.framework.Assert;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

import utilities.LoginDataProvider;


//Data is valid -login sucess-test pass---logout
	             //login failed---test fail
//data is invalid --login sucess -test fail--logout
	                //login failed--test pas
	             
	public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider="LoginData", dataProviderClass = LoginDataProvider.class, groups="Datadrivern")
	public void verify_LoginDDT(String email, String pwd, String exp)
	{
		
		logger.info("********Starting TC003_LoginDDT ********");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.ClickLogin();
		
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.ClickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExist();
		
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				macc.CheckLogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		
	if(exp.equalsIgnoreCase("invalid"))
	{
		if(targetpage==true)
		{
			macc.CheckLogout();
			Assert.assertTrue(false);
		}
		
		else
		{
			Assert.assertTrue(true);
		}
	}
		
		
		
	}catch(Exception e)
		{
		   Assert.fail();
		
		}
		
		logger.info("********Finish TC003_LoginDDT ********");
	
	}

}
