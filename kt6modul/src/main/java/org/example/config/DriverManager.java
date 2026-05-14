package org.example.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            try {
                UiAutomator2Options options = new UiAutomator2Options()
                        .setPlatformName("Android")
                        .setDeviceName("Android Emulator")
                        .setAppPackage("org.wikipedia.beta")
                        .setAppActivity(".main.MainActivity")
                        .setNoReset(false)
                        .setNewCommandTimeout(Duration.ofSeconds(300));

                URL appiumServerURL = new URL("http://localhost:4723");
                System.out.println("Connecting to Appium server at: " + appiumServerURL);

                driver = new AppiumDriver(appiumServerURL, options);
                System.out.println("✓ Driver initialized successfully!");

            } catch (MalformedURLException e) {
                throw new RuntimeException("Invalid Appium server URL", e);
            } catch (Exception e) {
                System.err.println("✗ Failed to connect to Appium: " + e.getMessage());
                System.err.println("\nPlease make sure:");
                System.err.println("1. Appium server is running: 'appium' in terminal");
                System.err.println("2. Android emulator is running");
                System.err.println("3. Wikipedia Beta app is installed");
                throw new RuntimeException("Failed to connect to Appium server", e);
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}