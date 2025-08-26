package listeners;

import base.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import utils.ExtentManager;
import utils.ExtentTestManager;

public class ExtentReportListener implements ITestListener, ISuiteListener {
	private ExtentReports extent;

	@Override
	public void onStart(ISuite suite) {
		extent = ExtentManager.getInstance();
	}

	@Override
	public void onFinish(ISuite suite) {
		if (extent != null) {
			extent.flush();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		ExtentTestManager.setTest(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
		ExtentTestManager.unload();
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest test = ExtentTestManager.getTest();
		test.log(Status.FAIL, result.getThrowable());

		WebDriver driver = BaseClass.driver;  //driver is static so can be use
		if (driver != null) {
			String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
		}
		ExtentTestManager.unload();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
		ExtentTestManager.unload();
	}
}
