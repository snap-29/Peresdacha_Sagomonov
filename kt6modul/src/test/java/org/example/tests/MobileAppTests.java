package org.example.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.AppiumDriver;
import org.example.config.DriverManager;
import org.example.pages.MainPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MobileAppTests {
    private static AppiumDriver driver;
    private static MainPage mainPage;
    private static ExtentReports extent;
    private ExtentTest test;

    @BeforeAll
    public static void setup() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Приложение", "Wikipedia Beta");
        extent.setSystemInfo("Платформа", "Android");
        extent.setSystemInfo("Тестировщик", "Student");

        driver = DriverManager.getDriver();
        mainPage = new MainPage(driver);
    }

    @Test
    @Order(1)
    public void testSearchFunctionality() {
        ExtentTest test = extent.createTest("Поиск статьи", "Проверка функциональности поиска");
        try {
            mainPage.searchFor("Java programming");
            Thread.sleep(2000);
            boolean result = mainPage.isSearchResultDisplayed();
            assertTrue(result, "Результат поиска не отображается");
            test.log(Status.PASS, "Поиск работает корректно");
            test.log(Status.INFO, "Найден результат: " + mainPage.getFirstResultText());
            extent.flush();
        } catch (Exception e) {
            test.log(Status.FAIL, "Ошибка поиска: " + e.getMessage());
            extent.flush();
            throw new AssertionError("Тест провален", e);
        }
    }

    @Test
    @Order(2)
    public void testNavigationToArticle() {
        ExtentTest test = extent.createTest("Открытие статьи", "Навигация после поиска");
        try {
            mainPage.searchFor("Appium testing");
            Thread.sleep(2000);
            assertTrue(mainPage.isSearchResultDisplayed(), "Результаты поиска не отображаются");
            mainPage.openFirstResult();
            Thread.sleep(2000);
            test.log(Status.PASS, "Статья успешно открыта");
            extent.flush();
        } catch (Exception e) {
            test.log(Status.FAIL, "Навигация не удалась: " + e.getMessage());
            extent.flush();
            throw new AssertionError("Тест провален", e);
        }
    }

    @Test
    @Order(3)
    public void testMenuAvailability() {
        ExtentTest test = extent.createTest("Доступность меню", "Проверка UI элементов");
        try {
            mainPage.openMenu();
            test.log(Status.PASS, "Меню открывается");
            extent.flush();
        } catch (Exception e) {
            test.log(Status.FAIL, "Меню не реагирует: " + e.getMessage());
            extent.flush();
            throw new AssertionError("Тест провален", e);
        }
    }

    @AfterAll
    public static void tearDown() {
        if (extent != null) {
            extent.flush();
        }
        DriverManager.quitDriver();
    }
}