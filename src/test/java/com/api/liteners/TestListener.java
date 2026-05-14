package com.api.liteners;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TestListener implements ITestListener{
	
	public static final Logger log=LogManager.getLogger(TestListener.class);
	public ExtentSparkReporter reporter;
	public ExtentReports report;
	public ExtentTest test;
	String repName;
	
	@Override
	public void onStart(ITestContext context) {
		log.info("Test suite started");
		/*
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
		repName="Test-Report-"+timeStamp+".html";
		*/
		repName="Test-Report.html";
		reporter=new ExtentSparkReporter(System.getProperty("user.dir")+"//reports//"+repName);
		reporter.config().setDocumentTitle("SwiftAPI-AutomationFramework");
		reporter.config().setReportName("SwiftAPI-reports");
		reporter.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("Application", "StoreSwiftAPI");
		report.setSystemInfo("Operation System", System.getProperty("os.name"));
		report.setSystemInfo("User Name", System.getProperty("user.name"));
		report.setSystemInfo("Environment", "QA");
		report.setSystemInfo("User", "Manish");
	}

	@Override
	public void onFinish(ITestContext context) {
		log.info("Test suite finished");
		report.flush();
	}
	public void onTestStart(ITestResult result) {
		log.info("**********STARTED : "+result.getMethod().getMethodName()+"**********");
		log.info("Description : "+result.getMethod().getDescription());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("PASSED : "+result.getMethod().getMethodName());
		test=report.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.PASS, "Test Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		log.error("FAILED : "+result.getMethod().getMethodName());
		test=report.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.FAIL, result.getThrowable().getMessage());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		log.info("SKIPPED : "+result.getMethod().getMethodName());
		test=report.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.SKIP, result.getThrowable().getMessage());
	}

	

}
