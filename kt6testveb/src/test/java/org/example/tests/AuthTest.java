package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest extends BaseTest {

    @Test(priority = 1, description = "TC-01: Позитивная авторизация")
    public void testPositiveLogin() {
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        loginPage.login("test@example.com", "validPassword123");

        Assert.assertTrue(mainPage.isMainScreenLoaded(), "Главный экран не загрузился");
        System.out.println("TC-01 passed: Positive login successful");
    }

    @Test(priority = 2, description = "TC-02: Негативная авторизация - неверный пароль")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clearFields();

        loginPage.login("test@example.com", "wrongPassword");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Неверный пароль") || errorMessage.contains("Invalid"),
                "Сообщение об ошибке: " + errorMessage);
        loginPage.takeScreenshot("TC02_invalidPassword");
        System.out.println("TC-02 passed: Invalid password handled correctly");
    }

    @Test(priority = 3, description = "TC-03: Негативная авторизация - пустые поля")
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clearFields();

        loginPage.clickLogin();

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "Должно быть сообщение об ошибке");
        loginPage.takeScreenshot("TC03_emptyCredentials");
        System.out.println("TC-03 passed: Empty credentials handled");
    }
}