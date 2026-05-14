package org.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    // Используем тестовое окружение (пример с практикой)
    private static final String TEST_URL = "https://the-internet.herokuapp.com/login";

    @Test
    public void testLoginWithValidCredentials() {
        driver.get(TEST_URL);

        // Вводим логин
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("tomsmith");

        // Вводим пароль
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("SuperSecretPassword!");

        // Нажимаем кнопку входа
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Проверяем успешный вход
        WebElement successMessage = driver.findElement(By.cssSelector(".flash.success"));
        Assert.assertTrue(successMessage.isDisplayed(), "Success message should be displayed");
        Assert.assertTrue(successMessage.getText().contains("You logged into a secure area"));

        System.out.println("Login test passed on " + browserName);
    }

    @Test
    public void testLoginWithInvalidCredentials() {
        driver.get(TEST_URL);

        // Вводим неверные данные
        driver.findElement(By.id("username")).sendKeys("invalid_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Проверяем сообщение об ошибке
        WebElement errorMessage = driver.findElement(By.cssSelector(".flash.error"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Error message should be displayed");
        Assert.assertTrue(errorMessage.getText().contains("Your username is invalid"));

        System.out.println("Invalid login test passed on " + browserName);
    }
}