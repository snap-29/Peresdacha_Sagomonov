package org.example.grid;

import org.example.config.GridConfig;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;

import java.net.MalformedURLException;
import java.net.URL;

public class GridManager {

    public static WebDriver getDriver(String browser, String platform) throws MalformedURLException {
        Capabilities capabilities = getCapabilities(browser, platform);
        URL hubUrl = new URL(GridConfig.getHubUrl());
        return new RemoteWebDriver(hubUrl, capabilities);
    }

    private static Capabilities getCapabilities(String browser, String platform) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.setPlatformName(platform);
                return chromeOptions;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.setPlatformName(platform);
                return firefoxOptions;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.setPlatformName(platform);
                return edgeOptions;
            default:
                throw new IllegalArgumentException("Unknown browser: " + browser);
        }
    }
}