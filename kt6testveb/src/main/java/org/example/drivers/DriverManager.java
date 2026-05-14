package org.example.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AndroidDriver driver;
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    // Настройки тестируемого приложения (ЗАМЕНИТЕ НА РЕАЛЬНЫЕ)
    private static final String APP_PACKAGE = "com.financetracker.beta";
    private static final String APP_ACTIVITY = ".MainActivity";
    private static final String PLATFORM_VERSION = "13.0";
    private static final String DEVICE_NAME = "emulator-5554";

    public static AndroidDriver getDriver() {
        if (driver == null) {
            try {
                UiAutomator2Options options = new UiAutomator2Options()
                        .setPlatformName("Android")
                        .setPlatformVersion(PLATFORM_VERSION)
                        .setDeviceName(DEVICE_NAME)
                        .setAppPackage(APP_PACKAGE)
                        .setAppActivity(APP_ACTIVITY)
                        .setAutomationName("UiAutomator2")
                        .setNoReset(false)
                        .setFullReset(false)
                        .setNewCommandTimeout(Duration.ofSeconds(120))
                        .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(30));

                driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
                System.out.println("Driver initialized successfully");
            } catch (MalformedURLException e) {
                throw new RuntimeException("Appium server URL is invalid: " + APPIUM_SERVER_URL, e);
            } catch (Exception e) {
                throw new RuntimeException("Failed to create driver: " + e.getMessage(), e);
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Driver closed");
        }
    }
}