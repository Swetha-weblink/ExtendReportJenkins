
package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import PomUtility.LoginPage;

public class baseclass {

    public WebDriver driver;
    public Properties p;
    public LoginPage lp;

    public static ExtentReports extent;

    // Load properties and initialize Extent Report
    @BeforeSuite
    public void loadProperties() throws IOException {

        p = new Properties();

        FileInputStream fis = new FileInputStream(
            "TestData.properties"
        );

        p.load(fis);
        fis.close();

        System.out.println("Properties loaded successfully");

        new File("test-output").mkdirs();

        ExtentSparkReporter spark =
                new ExtentSparkReporter(
                    "test-output/VtigerExtentReport.html"
                );

        extent = new ExtentReports();

        extent.attachReporter(spark);

        extent.setSystemInfo("Project", "Vtiger CRM");
        extent.setSystemInfo("Browser", "Edge");
        extent.setSystemInfo("Framework", "Selenium TestNG POM");

        System.out.println("Extent Report initialized");
    }

    // Launch Edge browser
    @BeforeClass
    public void launchBrowser() {

        EdgeOptions options = new EdgeOptions();

        // Run browser in headless mode for Jenkins
        options.addArguments("--headless=new");

        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--window-size=1920,1080");

        driver = new EdgeDriver(options);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get(p.getProperty("url"));

        lp = new LoginPage(driver);

        System.out.println("Edge browser launched successfully");
    }

    // Close browser
    @AfterClass(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }

    // Generate Extent Report
    @AfterSuite(alwaysRun = true)
    public void flushReport() {

        if (extent != null) {

            extent.flush();

            System.out.println("Extent Report generated");
        }
    }
}
