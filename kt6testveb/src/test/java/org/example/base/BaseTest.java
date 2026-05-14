package org.example.base;

import org.example.drivers.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {
    protected AndroidDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = DriverManager.getDriver();
        System.out.println("Test suite started");
    }

    @AfterSuite
    public void tearDown() {
        DriverManager.quitDriver();
        System.out.println("Test suite finished");
    }
}