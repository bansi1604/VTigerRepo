package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener
{
	JavaUtility jUtil=new JavaUtility();
	String dateTimeStamp=jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");
	
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println("Test method started");
		Reporter.log(methodName+"Test method started");
		
		//Creating fields in the extent reports for every test method getting executed
		test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//Fetching method name of the test method during run time
		String methodName=result.getMethod().getMethodName();
		//The below message will get printed in the console output window
		System.out.println("Test method executed successfully");
		//The below mwssage will get logged in TestNG report
		Reporter.log(methodName+"Test method executed successfully");
		//Logging the status as PASS in the extent reports for the test method getting executed successfully
		test.log(Status.PASS, methodName+"--executed successfully");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println("Test method failed");
		Reporter.log(methodName+"Test method failed");
		//Logging the status as FAIL in the extent reports for the test method getting failed
		test.log(Status.FAIL,methodName+"--Failed");
		//Logging the INFORMATION i.e, the throwable message in the extent reports for the failed test method
		test.log(Status.INFO,result.getThrowable());
		//Creating screenshot name with method name and date time stamp to make the 
		JavaUtility jUtil=new JavaUtility();
		String dateTimeStamp=jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");
		
		String screenshotName=methodName+"--"+dateTimeStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		try {
			//Capturing the screenshot of the webpage for a failed test method and returning the absolute path
			String path=sUtil.takeScreenshotOfWebPage(BaseClass.sDriver, screenshotName);
			//Attaching screenshot to the failed test in extent report by passing the absolute path of SS
			test.addScreenCaptureFromPath(path);
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println("Test method Skipped");
		Reporter.log(methodName+"Test method Skipped");
		//
		test.log(Status.SKIP,methodName+"--Skipped");
		
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Suite execution started");

		
		//Configration the extent report i.e., setting name,path and other configration
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Extent Reports\\report--"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("VTiger Execution Reports");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.DARK);
		
		//Genarating an empty Extent report with all the configration done using ExtentSoarkReporter
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http://localhost:8888");
		reports.setSystemInfo("Base Platform","Windows");
		reports.setSystemInfo("Base browser","Chrome");
		reports.setSystemInfo("Test Engineer","Bansi");
		
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Suite Execution ended");
		
		//Flushing the Extent reports to the specidied location
		reports.flush();
	}
	
}
