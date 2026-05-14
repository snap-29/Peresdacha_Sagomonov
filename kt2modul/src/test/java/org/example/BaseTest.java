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

    private static final String BASE_URL = "https://market.yandex.ru";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        jsExecutor = (JavascriptExecutor) driver;

        driver.get(BASE_URL);

        waitForPageLoad();
        acceptCookies();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                Set<Cookie> cookies = driver.manage().getCookies();
                System.out.println("Количество cookies после теста: " + cookies.size());
                driver.manage().deleteAllCookies();
            } catch (Exception e) {
                System.out.println("Ошибка при очистке cookies: " + e.getMessage());
            }

            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Ошибка при закрытии драйвера: " + e.getMessage());
            }
        }
    }

    protected void acceptCookies() {
        try {
            By[] cookieSelectors = {
                    By.xpath("//button[contains(text(), 'Согласен')]"),
                    By.xpath("//button[contains(text(), 'Соглашаюсь')]"),
                    By.xpath("//button[contains(@class, 'cookie')]"),
                    By.cssSelector("[data-testid='cookie-accept']")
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
            System.out.println("Кнопка принятия cookies не найдена");
        }
    }

    protected void switchToIframe(By iframeLocator) {
        try {
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(iframeLocator));
            driver.switchTo().frame(iframe);
            System.out.println("Переключились на iframe");
        } catch (TimeoutException e) {
            System.out.println("Iframe не найден");
        }
    }

    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    protected void scrollToElement(WebElement element) {
        try {
            jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected void waitForPageLoad() {
        try {
            wait.until(driver -> jsExecutor.executeScript("return document.readyState").equals("complete"));
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Ожидание загрузки страницы: " + e.getMessage());
        }
    }

    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement findClickableElement(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement findVisibleElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}