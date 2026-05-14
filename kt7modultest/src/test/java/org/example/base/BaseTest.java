package org.example.base;

package org.example.base;

import org.example.config.GridConfig;
import org.example.listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import java.net.MalformedURLException;
import java.net.URL;

@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;
    protected String browserName;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        // Получаем браузер из системного свойства или используем Chrome по умолчанию
        browserName = System.getProperty("browser", "chrome");

        GridConfig.BrowserType browserType;
        switch (browserName.toLowerCase()) {
            case "firefox":
                browserType = GridConfig.BrowserType.FIREFOX;
                break;
            case "edge":
                browserType = GridConfig.BrowserType.EDGE;
                break;
            default:
                browserType = GridConfig.BrowserType.CHROME;
        }

        // Подключение к Selenium Grid Hub
        driver = new RemoteWebDriver(
                new URL(GridConfig.GRID_HUB_URL),
                GridConfig.getCapabilities(browserType, getPlatform())
        );

        driver.manage().window().maximize();
        System.out.println("Test started on: " + browserName + " via Selenium Grid");
    }

    private org.openqa.selenium.Platform getPlatform() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            return org.openqa.selenium.Platform.WINDOWS;
        } else if (os.contains("mac")) {
            return org.openqa.selenium.Platform.MAC;
        } else {
            return org.openqa.selenium.Platform.LINUX;
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Test finished on: " + browserName);
        }
    }
}{
}
