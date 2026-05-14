package org.example.config;

import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;

public class GridConfig {

    // Selenium Grid Hub URL (локальный по умолчанию)
    public static final String GRID_HUB_URL = "http://localhost:4444";

    // Типы браузеров для параллельного тестирования
    public enum BrowserType {
        CHROME, FIREFOX, EDGE
    }

    // Получение capabilities для конкретного браузера
    public static DesiredCapabilities getCapabilities(BrowserType browser, Platform platform) {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        switch (browser) {
            case CHROME:
                capabilities.setBrowserName("chrome");
                break;
            case FIREFOX:
                capabilities.setBrowserName("firefox");
                break;
            case EDGE:
                capabilities.setBrowserName("MicrosoftEdge");
                break;
        }

        capabilities.setPlatform(platform);
        return capabilities;
    }

    // Настройка параметров для разных ОС
    public static DesiredCapabilities getCapabilitiesForOS(BrowserType browser, String os) {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName(browser.name().toLowerCase());

        switch (os.toLowerCase()) {
            case "windows":
                caps.setPlatform(Platform.WINDOWS);
                break;
            case "mac":
                caps.setPlatform(Platform.MAC);
                break;
            case "linux":
                caps.setPlatform(Platform.LINUX);
                break;
            default:
                caps.setPlatform(Platform.ANY);
        }

        return caps;
    }
}