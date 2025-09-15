package nimesharajaguru.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import nimesharajaguru.Resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	
	ExtentTest test;
	

	ExtentReports extent = ExtentReporterNG.getReportObject();

	ThreadLocal<ExtentTest> extentTest = new ThreadLocal <ExtentTest> ();
	
    @Override
    public void onTestStart(ITestResult result) {
        // Called when a test method starts
    	 test = extent.createTest(result.getMethod().getMethodName());
    	 extentTest.set(test); //unique thread id
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Called when a test passes
    	
    	extentTest.get().log(Status.PASS,"Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Called when a test fails
    	
    	extentTest.get().fail(result.getThrowable()); //
    	try {
    		
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    	test.log(Status.FAIL,"Test Failed");
    	test.fail(result.getThrowable());
    	
    	//take screenshot and attach to report
    	
    	String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	test.addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
    }

    
    public void onFinish(ITestContext context) {
    	
    	extent.flush();
    	
    }
    
    
    @Override
    public void onTestSkipped(ITestResult result) {
        // Called when a test is skipped
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Called when a test fails but is within success percentage
    }

}
