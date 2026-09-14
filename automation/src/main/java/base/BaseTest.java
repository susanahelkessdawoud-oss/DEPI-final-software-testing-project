package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

/**
 * Base class for every TestNG test class in the framework.
 * Responsible for:
 *  - starting/stopping the WebDriver around each @Test method
 *  - initializing a single shared ExtentReports HTML report for the whole suite
 *  - exposing a per-test ExtentTest node that test classes can log steps to
 *
 * Test classes should extend this class and call navigateToBaseUrl() (or
 * similar) at the start of each test rather than managing the driver
 * themselves.
 */
public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extentReports;
    protected ExtentTest extentTest;

    @BeforeSuite(alwaysRun = true)
    public void setUpReport() {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        sparkReporter.config().setDocumentTitle("DEPI E-Commerce Automation Report");
        sparkReporter.config().setReportName("Selenium + TestNG Execution Report");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("Application Under Test", ConfigReader.baseUrl());
        extentReports.setSystemInfo("Framework", "Selenium WebDriver + TestNG + Page Object Model");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    protected void navigateToBaseUrl() {
        driver.get(ConfigReader.baseUrl());
    }
}
