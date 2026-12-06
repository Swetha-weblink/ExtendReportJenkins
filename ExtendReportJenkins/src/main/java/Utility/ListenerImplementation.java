
package Utility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;

import Utility.baseclass;

public class ListenerImplementation implements ITestListener {

    // Create test entry when test starts
    @Override
    public void onTestStart(ITestResult result) {

        String testName =
                result.getMethod().getMethodName();

        baseclass.extent.createTest(testName);

        System.out.println("Test Started: " + testName);
    }

    // Update report when test passes
    @Override
    public void onTestSuccess(ITestResult result) {

        String testName =
                result.getMethod().getMethodName();

        // Create and mark test as passed
        ExtentTest test =
                baseclass.extent.createTest(testName);

        test.pass("Test Passed Successfully");

        System.out.println("Test Passed: " + testName);
    }

    // Update report when test fails
    @Override
    public void onTestFailure(ITestResult result) {

        String testName =
                result.getMethod().getMethodName();

        ExtentTest test =
                baseclass.extent.createTest(testName);

        test.fail("Test Failed");

        test.fail(result.getThrowable());

        // Capture screenshot
        Object instance = result.getInstance();

        if (instance instanceof baseclass) {

            WebDriver driver =
                    ((baseclass) instance).driver;

            if (driver != null) {

                try {

                    String screenshot =
                            ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BASE64);

                    test.addScreenCaptureFromBase64String(
                            screenshot,
                            "Failure Screenshot");

                } catch (Exception e) {

                    test.warning(
                            "Screenshot capture failed: "
                            + e.getMessage());
                }
            }
        }

        System.out.println("Test Failed: " + testName);
    }

    // Update report when test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {

        String testName =
                result.getMethod().getMethodName();

        ExtentTest test =
                baseclass.extent.createTest(testName);

        test.skip("Test Skipped");

        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        }

        System.out.println("Test Skipped: " + testName);
    }
}
