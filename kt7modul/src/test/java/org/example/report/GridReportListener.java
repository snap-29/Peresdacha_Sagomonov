package org.example.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class GridReportListener implements ITestListener {

    private static ExtentReports extent;
    private static Map<String, ExtentTest> testMap = new HashMap<>();
    private static Map<String, TestResult> resultMap = new HashMap<>();

    static {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(
                "test-output/SeleniumGridReport_" + timestamp + ".html"
        );
        sparkReporter.config().setDocumentTitle("Selenium Grid Test Report");
        sparkReporter.config().setReportName("Distributed Testing Report");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Environment", "Distributed Selenium Grid");
        extent.setSystemInfo("Hub URL", System.getProperty("grid.hub.url", "http://localhost:4444"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = getTestKey(result);
        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName() + " [" + getBrowser(result) + " on " + getPlatform(result) + "]"
        );
        testMap.put(testName, test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = getTestKey(result);
        ExtentTest test = testMap.get(testName);
        test.log(Status.PASS, "Test passed successfully");
        test.log(Status.INFO, "Browser: " + getBrowser(result));
        test.log(Status.INFO, "Platform: " + getPlatform(result));

        resultMap.put(testName, new TestResult(true, getBrowser(result), getPlatform(result)));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestKey(result);
        ExtentTest test = testMap.get(testName);
        test.log(Status.FAIL, "Test failed: " + result.getThrowable().getMessage());
        test.log(Status.INFO, "Browser: " + getBrowser(result));
        test.log(Status.INFO, "Platform: " + getPlatform(result));

        resultMap.put(testName, new TestResult(false, getBrowser(result), getPlatform(result),
                result.getThrowable().getMessage()));
    }

    @Override
    public void onFinish(ITestContext context) {
        analyzeResults();
        extent.flush();
        generateAnalysisReport();
    }

    private void analyzeResults() {
        int total = resultMap.size();
        long passed = resultMap.values().stream().filter(r -> r.passed).count();
        long failed = total - passed;

        Map<String, Integer> browserFailures = new HashMap<>();
        Map<String, Integer> platformFailures = new HashMap<>();

        for (Map.Entry<String, TestResult> entry : resultMap.entrySet()) {
            if (!entry.getValue().passed) {
                browserFailures.merge(entry.getValue().browser, 1, Integer::sum);
                platformFailures.merge(entry.getValue().platform, 1, Integer::sum);
            }
        }

        extent.createTest("Analysis Summary")
                .log(Status.INFO, "Total Tests: " + total)
                .log(Status.INFO, "Passed: " + passed)
                .log(Status.INFO, "Failed: " + failed)
                .log(Status.INFO, "Success Rate: " + String.format("%.2f%%", (passed * 100.0 / total)))
                .log(Status.WARNING, "Browser failures: " + browserFailures)
                .log(Status.WARNING, "Platform failures: " + platformFailures);
    }

    private void generateAnalysisReport() {
        System.out.println("\n========== SELENIUM GRID TEST ANALYSIS REPORT ==========");
        System.out.println("Total tests executed: " + resultMap.size());
        System.out.println("Passed: " + resultMap.values().stream().filter(r -> r.passed).count());
        System.out.println("Failed: " + resultMap.values().stream().filter(r -> !r.passed).count());
        System.out.println("\n--- Failed Tests Details ---");

        for (Map.Entry<String, TestResult> entry : resultMap.entrySet()) {
            if (!entry.getValue().passed) {
                System.out.println("✗ " + entry.getKey());
                System.out.println("  Browser: " + entry.getValue().browser);
                System.out.println("  Platform: " + entry.getValue().platform);
                System.out.println("  Error: " + entry.getValue().errorMessage);
                System.out.println();
            }
        }
        System.out.println("======================================================\n");
    }

    private String getTestKey(ITestResult result) {
        return result.getMethod().getMethodName();
    }

    private String getBrowser(ITestResult result) {
        return result.getTestContext().getCurrentXmlTest().getParameter("browser");
    }

    private String getPlatform(ITestResult result) {
        return result.getTestContext().getCurrentXmlTest().getParameter("platform");
    }

    private static class TestResult {
        boolean passed;
        String browser;
        String platform;
        String errorMessage;

        TestResult(boolean passed, String browser, String platform) {
            this(passed, browser, platform, null);
        }

        TestResult(boolean passed, String browser, String platform, String errorMessage) {
            this.passed = passed;
            this.browser = browser;
            this.platform = platform;
            this.errorMessage = errorMessage;
        }
    }
}