package org.example.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    // Локаторы (ЗАМЕНИТЕ ID НА РЕАЛЬНЫЕ ИЗ ВАШЕГО ПРИЛОЖЕНИЯ)
    private final By emailField = By.id("com.financetracker.beta:id/email_input");
    private final By passwordField = By.id("com.financetracker.beta:id/password_input");
    private final By loginButton = By.id("com.financetracker.beta:id/login_btn");
    private final By errorMessage = By.id("com.financetracker.beta:id/error_tv");
    private final By registerLink = By.id("com.financetracker.beta:id/register_link");

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public void enterEmail(String email) {
        sendKeys(emailField, email);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void clickLogin() {
        waitAndClick(loginButton);
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }

    public void clickRegister() {
        waitAndClick(registerLink);
    }

    public void clearFields() {
        driver.findElement(emailField).clear();
        driver.findElement(passwordField).clear();
    }
}