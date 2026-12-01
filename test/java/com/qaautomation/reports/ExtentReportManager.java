package com.qaautomation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extentReports;

    public static ExtentReports getReportInstance() {

        if (extentReports == null) {

            // Set the HTML report location
            ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter("test-output/ExtentReport.html");

            // Configure report information
            sparkReporter.config().setDocumentTitle("Selenium Automation Test Report");
            sparkReporter.config().setReportName("E-Commerce Automation Test Results");

            // Create ExtentReports instance
            extentReports = new ExtentReports();

            extentReports.attachReporter(sparkReporter);

            // Add project information
            extentReports.setSystemInfo("Project Name", "Selenium E-Commerce Automation");
            extentReports.setSystemInfo("Testing Framework", "Selenium WebDriver");
            extentReports.setSystemInfo("Programming Language", "Java");
            extentReports.setSystemInfo("Test Framework", "TestNG");
            extentReports.setSystemInfo("Build Tool", "Maven");
            extentReports.setSystemInfo("Browser", "Chrome");
        }

        return extentReports;
    }
}

