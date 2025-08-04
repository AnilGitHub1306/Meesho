package com.meesho.base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.meesho.utils.Utility;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

	public static WebDriver driver;
	protected static Logger log ;
	
	protected Logger getLog() 
	{
		return log= LogManager.getLogger(getClass());
	}
	
	@BeforeMethod
	public void setUp() {
		log = getLog();
		WebDriverManager.chromedriver().setup();
		log.info("Chrome driver in setup");
		driver = new ChromeDriver();
		log.info("Chrome browser is open");
		driver.manage().window().maximize();
		log.info("window maximized");
		driver.manage().deleteAllCookies();
		log.info("All cookies are deleted");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		log.info("page load timeout is set");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		log.info("Implicit wait added");
		driver.get(Utility.getConfigPropertiesFileData("Url"));
		log.info("Url open");
	}
	
	@AfterMethod
	public void tearDown()
	{
		if(driver!=null)
		{driver.quit();
		log.info("Browser is closed");}
	}

}
