package org.example.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportUtils {
    private static ExtentReports extent;
    private static ExtentTest test;

    private static ExtentReports getInstance() {
        if (extent == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String reportPath = "test-output/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Selenium Grid Test Report");
            sparkReporter.config().setReportName("Distributed Testing Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Selenium Grid", "http://localhost:4444");
        }
        return extent;
    }

    public static void startTest(String testName, String browser) {
        test = getInstance().createTest(testName);
        test.info("Running test on browser: " + browser);
    }

    public static void passTest(String message) {
        if (test != null) {
            test.pass(message);
        }
    }

    public static void failTest(String message) {
        if (test != null) {
            test.fail(message);
        }
    }

    public static void skipTest(String message) {
        if (test != null) {
            test.skip(message);
        }
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report generated successfully!");
        }
    }
}