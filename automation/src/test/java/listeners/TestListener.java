package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

import java.lang.reflect.Field;

/**
 * TestNG listener wired up via testng.xml. Creates one ExtentTest node per
 * test method, logs pass/fail/skip status, and captures a screenshot on
 * failure by reaching into the running test instance's protected `driver`
 * field via reflection (keeps BaseTest's driver field protected/simple
 * rather than exposing a public getter just for the listener).
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = BaseTest.extentReports.createTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription());
        setExtentTest(result, test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getExtentTest(result).log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = getExtentTest(result);
        test.log(Status.FAIL, result.getThrowable());

        WebDriver driver = getDriver(result);
        if (driver != null) {
            String path = ScreenshotUtils.capture(driver, result.getMethod().getMethodName());
            if (path != null) {
                try {
                    test.addScreenCaptureFromPath(path);
                } catch (Exception e) {
                    test.log(Status.WARNING, "Could not attach screenshot: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        getExtentTest(result).log(Status.SKIP, "Test skipped: " +
                (result.getThrowable() != null ? result.getThrowable().getMessage() : "no reason given"));
    }

    @Override
    public void onFinish(ITestContext context) {
        BaseTest.extentReports.flush();
    }

    // --- helpers -------------------------------------------------------

    private static final java.util.Map<String, ExtentTest> TEST_NODES = new java.util.HashMap<>();

    private void setExtentTest(ITestResult result, ExtentTest test) {
        TEST_NODES.put(result.getMethod().getMethodName(), test);
    }

    private ExtentTest getExtentTest(ITestResult result) {
        return TEST_NODES.get(result.getMethod().getMethodName());
    }

    private WebDriver getDriver(ITestResult result) {
        try {
            Object instance = result.getInstance();
            Field driverField = BaseTest.class.getDeclaredField("driver");
            driverField.setAccessible(true);
            return (WebDriver) driverField.get(instance);
        } catch (Exception e) {
            System.err.println("Could not retrieve driver for screenshot: " + e.getMessage());
            return null;
        }
    }
}
