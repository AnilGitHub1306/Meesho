package com.meesho.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.meesho.utils.Utility;

public class HomePage {
	
	private WebDriver driver;
	
	public HomePage( WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	
	@FindBy (xpath="//img[@alt='Meesho Logo']") private WebElement meeshoLogo;
	
	public boolean presenceOfMeeshoLogo()
	{return meeshoLogo.isDisplayed();}
	
	public String homePageTitle() {
        return driver.getTitle();
    }

}
