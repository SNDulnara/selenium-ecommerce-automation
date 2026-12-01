package com.qaautomation.base;

import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.qaautomation.drivers.DriverFactory;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.qaautomation.config.ConfigReader;
import com.qaautomation.reports.ExtentReportManager;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method) {

        // Load configuration settings
        ConfigReader.loadProperties();

        // Get ExtentReports instance
        ExtentReports extent = ExtentReportManager.getReportInstance();
        test = extent.createTest(method.getName());

        // Create browser using DriverFactory
String browser = ConfigReader.getProperty("browser");
driver = DriverFactory.createDriver(browser);

        // Maximize browser window
        driver.manage().window().maximize();

        // Configure explicit wait using properties file
        int explicitWait = Integer.parseInt(
            ConfigReader.getProperty("explicitWait")
        );

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(explicitWait)
        );

        // Open application URL from properties file
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {

            test.log(Status.PASS, "Test Passed");

        } else if (result.getStatus() == ITestResult.FAILURE) {

            test.log(Status.FAIL, "Test Failed");
            test.fail(result.getThrowable());

            captureScreenshot(result.getName());

        } else if (result.getStatus() == ITestResult.SKIP) {

            test.log(Status.SKIP, "Test Skipped");

            if (result.getThrowable() != null) {
                test.skip(result.getThrowable());
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }

    // Capture screenshot when a test fails
    private void captureScreenshot(String testName) {

        if (driver == null) {
            return;
        }

        try {

            Path screenshotDirectory = Paths.get(
                "test-output", "screenshots"
            );

            Files.createDirectories(screenshotDirectory);

            String fileName = testName + "_"
                + System.currentTimeMillis() + ".png";

            Path screenshotPath = screenshotDirectory.resolve(fileName);

            File screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

            Files.copy(screenshot.toPath(), screenshotPath);

            test.addScreenCaptureFromPath(
                "screenshots/" + fileName,
                "Failure Screenshot"
            );

        } catch (Exception e) {

            test.log(
                Status.WARNING,
                "Unable to capture screenshot: " + e.getMessage()
            );
        }
    }

    @AfterSuite
    public void finishReport() {
        ExtentReportManager.getReportInstance().flush();
    }
}
