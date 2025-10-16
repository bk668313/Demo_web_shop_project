package testBase;

import java.io.File;
import java.net.URL;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.openqa.selenium.remote.RemoteWebDriver;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	
	public static  WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"sanity","Regression","Datadrivern"})
	@Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException {
		
		WebDriverManager.chromedriver().setup();
		
		
		FileReader file=new FileReader("./src//test//resources//config.properties");
		 Properties p = new Properties();
		 p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		//this is for grid set up
		if(p.getProperty("excution_env").equalsIgnoreCase("remote"))
			{
			DesiredCapabilities Capabilities =new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows"))
			{
				Capabilities.setPlatform(Platform.WIN10);
			}
			
			
			switch(br.toLowerCase())
			{
			case "chrome": Capabilities.setBrowserName("chrome");
			                break;
			case "edge" : Capabilities.setBrowserName("edge");
                           break;
            default:System.out.println("no matching browser");
                            return;
			                
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),Capabilities);
			
			}
		
		
		if(p.getProperty("excution_env").equalsIgnoreCase("local"))
	
		{
		
		switch(br.toLowerCase())
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge"   :driver=new EdgeDriver();break;
		default :System.out.println("invalid browser");
		          return;
		}
		}
		//till here grid code
      
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups= {"sanity","Regression","Datadrivern"})
    public void teardown() {
        driver.quit();
    }
    
    public String randomString()
    {
    	String generatedString=RandomStringUtils.randomAlphabetic(5);
    	return generatedString;
    }
    
    public String randomNumber()
    {
    	String generatedNumber=RandomStringUtils.randomNumeric(10);
    	return generatedNumber;
    }
    
    public String randomAlphaNumeric()
    {
    	String generatedString=RandomStringUtils.randomAlphabetic(5);
    	String generatedNumber=RandomStringUtils.randomNumeric(10);
    	return (generatedString+"@"+generatedNumber);
    }
    
    
    public String capturescreen(String tname)  throws IOException {
    	
    	String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
    	
    	TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
    	File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
    	
    	String targetFilePath=System.getProperty("user.dir")+"\\Screenshot\\" + tname + "_" + timeStamp + ".png";
    	File targetFile=new File(targetFilePath);
    	
    	sourceFile.renameTo(targetFile);
    	return targetFilePath;
    	
    }
    
    
    
}
  
  


