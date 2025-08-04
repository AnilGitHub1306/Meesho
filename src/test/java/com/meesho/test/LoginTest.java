package com.meesho.test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.meesho.base.Base;

@Listeners(com.meesho.listeners.MyListeners.class)
public class LoginTest extends Base {
	
	@Test
	public void verifyLoginFunctinalityWithValidCredentials()
	{
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		log.info("login successful");
		
	}

}
