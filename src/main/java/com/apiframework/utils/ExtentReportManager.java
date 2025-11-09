package com.apiframework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentReportManager - Manages HTML report generation
 * This creates beautiful HTML reports after test execution
 */
public class ExtentReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static String reportPath;

    /**
     * Initialize Extent Report
     */
    public static void initReport() {
        if (extent == null) {
            // Create reports directory if not exists
            File reportDir = new File("test-output/ExtentReports");
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }

            // Generate report file name with timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            reportPath = reportDir + "/API_Test_Report_" + timestamp + ".html";

            // Initialize ExtentSparkReporter
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("API Automation Report");
            sparkReporter.config().setReportName("REST Assured Test Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

            // Initialize ExtentReports and attach reporter
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Test Engineer", "API Test Team");
        }
    }

    /**
     * Create a test in the report
     */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = extent.createTest(testName, description);
        extentTest.set(test);
        return test;
    }

    /**
     * Get current test
     */
    public static ExtentTest getTest() {
        return extentTest.get();
    }

    /**
     * Safe logging - only logs if ExtentTest is initialized
     * This prevents NullPointerException when running tests individually
     */
    public static void logInfo(String message) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.info(message);
        }
    }

    /**
     * Safe logging for pass status
     */
    public static void logPass(String message) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.pass(message);
        }
    }

    /**
     * Safe logging for fail status
     */
    public static void logFail(String message) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.fail(message);
        }
    }

    /**
     * Flush report - write everything to HTML file
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("\n====================================");
            System.out.println("Report generated at: " + reportPath);
            System.out.println("====================================\n");
        }
    }

    /**
     * Get report path
     */
    public static String getReportPath() {
        return reportPath;
    }
}

