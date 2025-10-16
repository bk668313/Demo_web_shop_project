package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
	
	WebDriver driver;
	
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//input[@id='gender-female']")
	WebElement rdgender;
	
	@FindBy(xpath="//input[@id='FirstName']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='LastName']")
	WebElement txtLastName;
	
	
	@FindBy(xpath="//input[@id='Email']")
	WebElement txtemail;
	
	
	@FindBy(xpath="//input[@id='Password']")
	WebElement txtpassword;
	
	
	@FindBy(xpath="//input[@id='ConfirmPassword']")
	WebElement txtconfirmpassword;
	
	@FindBy(xpath="//input[@id='register-button']")
	WebElement btnRegister;
	
	@FindBy(xpath="//div[@class='result']")
	WebElement msgconfirm;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement btncontinue;
	
	
	public void selectGender() {
		rdgender.click();
    }  
        
        
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}   
      
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
	}   
	
	public void setEmail(String email) {
		txtemail.sendKeys(email);
	}   
	
	
	public void setPassword(String pwd) {
		txtpassword.sendKeys(pwd);
	}   
	
	
	public void setConfirmPassword(String ConPass) {
		txtconfirmpassword.sendKeys(ConPass);
	}   
	
	public void ClickRegister() {
		btnRegister.click();
	}   
	
	 public String getConfirmationMessage() {
		 try
		 {
			 return(msgconfirm.getText());
		 }catch(Exception e)
		 {
			 return(e.getMessage());
		 }
	       
	    }  
	
	public void setContinue() {
		btncontinue.click();
	}   
	
}




   
        
        
        
        
        
        
        
        


