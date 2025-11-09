package com.apiframework.listeners;

import com.apiframework.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - TestNG Listener for managing test lifecycle
 * This listener integrates with Extent Reports to generate beautiful HTML reports
 * It automatically captures test results (pass/fail/skip)
 */
public class TestListener implements ITestListener {

    /**
     * Called when test suite starts
     */
    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n========================================");
        System.out.println("Test Suite Started: " + context.getName());
        System.out.println("========================================\n");
        ExtentReportManager.initReport();
    }

    /**
     * Called when test suite finishes
     */
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n========================================");
        System.out.println("Test Suite Finished: " + context.getName());
        System.out.println("Total Passed: " + context.getPassedTests().size());
        System.out.println("Total Failed: " + context.getFailedTests().size());
        System.out.println("Total Skipped: " + context.getSkippedTests().size());
        System.out.println("========================================\n");
        ExtentReportManager.flushReport();
    }

    /**
     * Called when a test method starts
     */
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n>>> Starting Test: " + result.getMethod().getMethodName());
        String description = result.getMethod().getDescription() != null ?
                result.getMethod().getDescription() : "No description available";
        ExtentReportManager.createTest(result.getMethod().getMethodName(), description);
    }

    /**
     * Called when a test method passes
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("<<< Test PASSED: " + result.getMethod().getMethodName() + "\n");
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    /**
     * Called when a test method fails
     */
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("<<< Test FAILED: " + result.getMethod().getMethodName());
        System.out.println("Failure Reason: " + result.getThrowable().getMessage() + "\n");
        ExtentReportManager.getTest().log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());
    }

    /**
     * Called when a test method is skipped
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("<<< Test SKIPPED: " + result.getMethod().getMethodName() + "\n");
        ExtentReportManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.SKIP, result.getThrowable());
    }
}

