package com.meesho.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.meesho.base.Base;
import com.meesho.utils.ExtentManager;

public class MyListeners extends Base implements ITestListener{

	ExtentReports extent;
	ExtentTest extentTest;
	TakesScreenshot ts;
	File sourceFile;
	File destFile;
	String screenshotpath;
	
	
	@Override
	public void onStart(ITestContext context) 
	{
		extent = ExtentManager.getExtentInstance();
	}
	
	@Override
	public void onTestStart(ITestResult result) 
	{
		 extentTest = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		extentTest.log(Status.PASS, "Test pass: "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		extentTest.log(Status.FAIL, "Test Fail: "+result.getMethod().getMethodName());
		screenshotpath = System.getProperty("user.dir")+File.separator+"screenshot"+File.separator+result.getMethod().getMethodName()+".jpg";
		 try 
		 {
		 ts = (TakesScreenshot)driver; 
		 sourceFile = ts.getScreenshotAs(OutputType.FILE) ;
		 destFile = new File(screenshotpath); 
		 FileHandler.copy(sourceFile, destFile);
		 } 
		 catch (IOException e) 
		 {
			e.printStackTrace();
		 }
		 extentTest.addScreenCaptureFromPath(screenshotpath);
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		extentTest.log(Status.SKIP, "Test Skip: "+result.getMethod().getMethodName());
	}

	@Override
	public void onFinish(ITestContext context) 
	{
		extent.flush();
	}
	

}
