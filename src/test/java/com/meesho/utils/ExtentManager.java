package com.meesho.utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;
	  
	public static ExtentReports getExtentInstance()
	{
		if (extent == null) {
            String reportPath = System.getProperty("user.dir") + File.separator+"reports"+File.separator+"ExtentReport.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setDocumentTitle("Meesho Automation Report");
            reporter.config().setReportName("Test Results");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Anil Adhav");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Platform", "Windows 10");
        }
        return extent;
	}

}
