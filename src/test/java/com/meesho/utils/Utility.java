package com.meesho.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.meesho.base.Base;

public class Utility extends Base{
	
	public static Properties prop;
	public static File file;
	public static FileInputStream fis;
	
	public static String getConfigPropertiesFileData(String propertyKey) 
	{
		try {
			String configFilePath = System.getProperty("user.dir") + File.separator + "testData" + File.separator+ "config.properties";
			prop = new Properties();
			file = new File(configFilePath);
			fis = new FileInputStream(file);
			prop.load(fis);
			} 
		catch (Throwable e) 
			{
			e.printStackTrace();
			}
		return	prop.getProperty(propertyKey);
	}
	
	
	public static String getPageTitle()
	{
		return driver.getTitle();
	}

}
