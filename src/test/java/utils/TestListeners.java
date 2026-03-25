package utils;




import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentManager;
import utils.Screenshot;

public class TestListeners implements ITestListener{

    private static ExtentReports extent;
    public static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        extent = ExtentManager.getReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        tlTest.set(test);
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        tlTest.get().pass("Test Passed");
        try {
            BaseTest base = (BaseTest) result.getInstance();
            String name = result.getMethod().getMethodName();
            String relPath = utils.Screenshot.capture(base.driver, "PASS", name);
            String base64 = ((TakesScreenshot) base.driver).getScreenshotAs(OutputType.BASE64);
            if (relPath != null) {
                tlTest.get().addScreenCaptureFromBase64String(base64);
            }
        } catch (Exception e) {
            tlTest.get().warning("PASS screenshot attach failed: " + e.getMessage());
        }
    }
    @Override
    public void onTestFailure(ITestResult result) {
        tlTest.get().fail(result.getThrowable());
        try {
            BaseTest base = (BaseTest) result.getInstance();
            String path = Screenshot.capture(base.driver, "FAIL",
                    result.getMethod().getMethodName());
            String base64 = ((TakesScreenshot) base.driver).getScreenshotAs(OutputType.BASE64);

            if (path != null) {
                tlTest.get().addScreenCaptureFromBase64String(base64);

            }
        } catch (Exception e) {
            tlTest.get().warning("Failed to attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        tlTest.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) extent.flush();
    }
}