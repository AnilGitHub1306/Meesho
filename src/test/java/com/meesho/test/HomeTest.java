package com.meesho.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.meesho.base.Base;
import com.meesho.pages.HomePage;
import com.meesho.utils.Utility;

@Listeners(com.meesho.listeners.MyListeners.class)
public class HomeTest extends Base{
	
	HomePage homePageObj;
	@Test
	public void verifyThatMeeshoLogoIsPresentOnTheHomepage()
	{
		homePageObj = new HomePage(driver);
		Assert.assertTrue(homePageObj.presenceOfMeeshoLogo());
		log.info("Test PASS :logo is resent on home page");
	}

}
