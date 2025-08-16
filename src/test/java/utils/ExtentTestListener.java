package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ExtentTestListener implements TestWatcher, BeforeAllCallback,
        AfterAllCallback, BeforeEachCallback, AfterTestExecutionCallback {

    private static ExtentReports extent;
    private static ExtentTest test;

    @Override
    public void beforeAll(ExtensionContext extensionContext) throws Exception {
        extent = ExtentManager.getExtentReport();
    }

    @Override
    public void beforeEach(ExtensionContext extensionContext) throws Exception {
        String testName = extensionContext.getDisplayName();
        test = extent.createTest(testName);
        test.log(Status.INFO, "Test started: " + testName);
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        if (context.getExecutionException().isPresent()) {
            WebDriver driver = DriverFactory.getDriver();
            if (driver != null) {
                String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                ExtentTest test = ExtentTestListener.getTest();
                test.addScreenCaptureFromBase64String(base64, "Failure Screenshot");
            }
        }
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        test.log(Status.PASS, "Test passed");
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        test.log(Status.FAIL, "Test failed: " + cause.getMessage());
    }

    @Override
    public void afterAll(ExtensionContext extensionContext) throws Exception {
        ExtentManager.flushReport();
    }

    public static ExtentTest getTest() {
        return test;
    }
}
