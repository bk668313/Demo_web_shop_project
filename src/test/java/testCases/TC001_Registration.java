package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegistrationPage;
import testBase.BaseClass;

public class TC001_Registration extends BaseClass {

    

    @Test(groups="Regression")
    public void verify_registration() {
    	
    	logger.info("*****Starting TC001_Registration********");
    	try
    	{
    	
        HomePage hp = new HomePage(driver);
        
        logger.info("*****Clikced on Registration********");
        
        hp.ClickRegister();

        RegistrationPage regp = new RegistrationPage(driver);
        
        logger.info("*****Providing cutomer details********");
        
        regp.selectGender();
        regp.setFirstName(randomString().toUpperCase());
        regp.setLastName(randomString().toUpperCase());
        regp.setEmail(randomString()+"@gmail.com"); // unique email
        
        
        String password=randomAlphaNumeric();
        regp.setPassword(password);
        regp.setConfirmPassword(password);
        regp.ClickRegister();
        
        logger.info("*****Validating expected message********");

        String confirmMsg = regp.getConfirmationMessage();
        
        if(confirmMsg.equals("Your registration completed"))
        {
        	Assert.assertTrue(true);
        }
        else
        {
        	logger.error("test failed");
    		logger.debug("debug logs");
        	Assert.assertTrue(false);
        }
        
        //Assert.assertEquals(confirmMsg, "Your registration completed", "Registration failed!");

        regp.setContinue();
        
        
    }
    	catch(Exception e)
    	{
    		
    		Assert.fail();
    	}
  
    	logger.info("*****Finish TC001_Registration********");
    }  
    
}
