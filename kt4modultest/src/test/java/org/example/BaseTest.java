package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.Set;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait longWait;
    protected JavascriptExecutor jsExecutor;
    protected TestReport testReport;

    private static final String BASE_URL = "https://market.yandex.ru";

    @BeforeMethod
    public void setUp() {
        testReport = TestReport.getInstance();

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--lang=ru");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        longWait = new WebDriverWait(driver, Duration.ofSeconds(35));
        jsExecutor = (JavascriptExecutor) driver;

        driver.get(BASE_URL);
        waitForPageLoad();
        acceptCookies();

        testReport.log("Тестовое окружение запущено");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Ошибка при закрытии драйвера: " + e.getMessage());
            }
        }
        testReport.saveReport();
    }

    protected void acceptCookies() {
        try {
            // Актуальные селекторы для кнопки cookies
            By[] cookieSelectors = {
                    By.xpath("//button[contains(text(), 'Согласен')]"),
                    By.xpath("//button[contains(text(), 'Соглашаюсь')]"),
                    By.xpath("//div[contains(@class, 'Cookie')]//button"),
                    By.cssSelector("button[data-testid='cookie-accept']"),
                    By.xpath("//button[contains(@class, 'Button2')][contains(text(), 'Согласен')]")
            };

            for (By selector : cookieSelectors) {
                try {
                    WebElement cookieButton = wait.until(ExpectedConditions.elementToBeClickable(selector));
                    cookieButton.click();
                    System.out.println("Cookies приняты");
                    Thread.sleep(1000);
                    break;
                } catch (Exception e) {
                    // Продолжаем поиск
                }
            }
        } catch (Exception e) {
            System.out.println("Кнопка cookies не найдена или уже принята");
        }
    }

    protected void waitForPageLoad() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected void scrollToElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }
}