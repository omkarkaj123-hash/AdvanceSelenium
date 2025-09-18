package ListnersCode;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseConf.Base;

public class ListnersImplement implements ITestListener, ISuiteListener {

	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	
	
	@Override
	public void onStart(ISuite suite) {
		Reporter.log("Excecution Started ",true);
		
		spark= new ExtentSparkReporter("./AdvanceReport/abc.html");
		spark.config().setDocumentTitle("Report");
		spark.config().setReportName("Report Name");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows11");
		report.setSystemInfo("Browser", "Chrome");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("Excecution Completed ");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("Excecution Started= "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Excecution Completed= "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		TakesScreenshot ss=(TakesScreenshot) Base.sd;
				String src = ss.getScreenshotAs(OutputType.BASE64);
				//File fos=new File("./abc.png");
				//FileHandler.copy(src, fos);
				test.addScreenCaptureFromBase64String(src,"abc");
				
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Excecution Skiped= "+result.getMethod().getMethodName());
		
		
	}
	

}
