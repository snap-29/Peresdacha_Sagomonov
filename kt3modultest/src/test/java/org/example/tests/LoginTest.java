package org.example.tests;

import org.example.pages.LoginPage;
import org.example.pages.HomePage;
import org.example.utils.ConfigReader;
import org.example.utils.WebDriverManagerUtil;  // ← правильный импорт
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        String browser = ConfigReader.getBrowser();
        if (browser == null) {
            browser = "chrome";
        }
        driver = WebDriverManagerUtil.getDriver(browser);  // ← использование класса
        loginPage = new LoginPage(driver);

        System.out.println("Browser: " + browser);
        System.out.println("URL: " + ConfigReader.getUrl());
        System.out.println("Username: " + ConfigReader.getUsername());
    }

    @Test
    @DisplayName("Успешная авторизация пользователя")
    public void testSuccessfulLogin() {
        String url = ConfigReader.getUrl();
        assertNotNull(url, "URL не указан в конфигурации");

        loginPage.open(url);

        String username = ConfigReader.getUsername();
        String password = ConfigReader.getPassword();

        assertNotNull(username, "Имя пользователя не указано");
        assertNotNull(password, "Пароль не указан");

        homePage = loginPage.login(username, password);

        assertTrue(homePage.isUserLoggedIn(), "Пользователь не авторизован");
        System.out.println("Тест успешно пройден!");
    }

    @Test
    @DisplayName("Проверка авторизации с неверными данными")
    public void testLoginWithInvalidCredentials() {
        String url = ConfigReader.getUrl();
        assertNotNull(url, "URL не указан в конфигурации");

        loginPage.open(url);

        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("invalid_password");
        loginPage.clickLoginButton();

        String errorMessage = loginPage.getErrorMessage();
        assertNotNull(errorMessage, "Сообщение об ошибке не отображается");
        System.out.println("Сообщение об ошибке: " + errorMessage);
    }

    @Test
    @DisplayName("Проверка пустых полей логина")
    public void testLoginWithEmptyCredentials() {
        String url = ConfigReader.getUrl();
        assertNotNull(url, "URL не указан в конфигурации");

        loginPage.open(url);

        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLoginButton();

        assertTrue(loginPage.isLoginButtonDisplayed(),
                "Кнопка входа должна отображаться");
    }

    @AfterEach
    public void tearDown() {
        if (homePage != null) {
            try {
                homePage.logout();
            } catch (Exception e) {
                System.out.println("Error during logout: " + e.getMessage());
            }
        }
        WebDriverManagerUtil.quitDriver();
    }
}