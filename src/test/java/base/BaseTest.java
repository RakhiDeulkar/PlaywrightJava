package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod // runs before every @Test
	public void setUp(Method method) {
		// Reporting
		extent = ExtentManager.getInstance();
		test = extent.createTest(method.getName());
		// Playwright setup
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();

		// page.setDefaultTimeout(4000); //default is 3 sec

	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		// Reporting Logic
		if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable()); // get throwable will give error or exception
			// Capture and attach screenshot
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			test.addScreenCaptureFromPath(screenshotPath);

		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Test Passed");
			// Capture and attach screenshot
			String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
			test.addScreenCaptureFromPath(screenshotPath);
			
			/*
			String projectPath=System.getProperty("user.dir");
			String absolutePath=projectPath+"/"+screenshotPath;
			test.addScreenCaptureFromPath(absolutePath);
			*/

		} else {
			test.skip("Test Skipped");
		}
		extent.flush(); // generating report
		// Browser cleanup
		if (browser != null)
			browser.close();
		if (playwright != null)
			playwright.close();
	}
}
