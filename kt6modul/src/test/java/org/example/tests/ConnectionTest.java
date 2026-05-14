package org.example.tests;

import io.appium.java_client.AppiumDriver;
import org.example.config.DriverManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ConnectionTest {

    @Test
    public void testAppiumConnection() {
        try {
            AppiumDriver driver = DriverManager.getDriver();
            assertNotNull(driver, "Driver should not be null");
            System.out.println("Session ID: " + driver.getSessionId());
            System.out.println("✓ Successfully connected to Appium!");
            DriverManager.quitDriver();
        } catch (Exception e) {
            System.err.println("✗ Failed to connect to Appium: " + e.getMessage());
            System.err.println("\nPlease make sure:");
            System.err.println("1. Appium server is running: 'appium' in terminal");
            System.err.println("2. Android emulator is running");
            System.err.println("3. Wikipedia Beta app is installed");
            throw e;
        }
    }
}