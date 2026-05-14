package org.example.listeners;

import org.example.utils.ReportUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String browser = System.getProperty("browser", "unknown");
        System.out.println("=== STARTING TEST: " + testName + " on " + browser + " ===");
        ReportUtils.startTest(testName, browser);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("=== TEST PASSED: " + testName + " ===");
        ReportUtils.passTest(testName + " - completed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String error = result.getThrowable().getMessage();
        System.err.println("=== TEST FAILED: " + testName + " ===");
        System.err.println("Error: " + error);
        ReportUtils.failTest(testName + " - failed: " + error);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("=== TEST SKIPPED: " + testName + " ===");
        ReportUtils.skipTest(testName + " - skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== SUITE FINISHED: " + context.getName() + " ===");
        System.out.println("Total tests: " + context.getAllTestMethods().length);
        System.out.println("Passed: " + context.getPassedTests().size());
        System.out.println("Failed: " + context.getFailedTests().size());
        System.out.println("Skipped: " + context.getSkippedTests().size());
        ReportUtils.flushReport();
    }
}