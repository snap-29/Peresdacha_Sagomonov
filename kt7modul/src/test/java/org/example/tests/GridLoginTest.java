package org.example.tests;

import org.example.config.GridConfig;
import org.example.grid.GridManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

public class GridLoginTest {

    protected WebDriver driver;
    protected String browser;
    protected String platform;

    @BeforeMethod
    @Parameters({"browser", "platform"})
    public void setUp(String browser, String platform) throws MalformedURLException {
        this.browser = browser;
        this.platform = platform;
        driver = GridManager.getDriver(browser, platform);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
    }

    @Test(description = "Test login with valid credentials")
    public void testLoginWithValidCredentials() {
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginButton.click();

        WebElement successMessage = driver.findElement(By.cssSelector(".flash.success"));
        Assert.assertTrue(successMessage.isDisplayed(), "Success message should be displayed");
        Assert.assertTrue(successMessage.getText().contains("You logged into a secure area"));
    }

    @Test(description = "Test login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        username.sendKeys("invaliduser");
        password.sendKeys("invalidpass");
        loginButton.click();

        WebElement errorMessage = driver.findElement(By.cssSelector(".flash.error"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Error message should be displayed");
        Assert.assertTrue(errorMessage.getText().contains("Your username is invalid"));
    }

    @Test(description = "Test page title verification")
    public void testPageTitle() {
        driver.get("https://the-internet.herokuapp.com/login");
        String title = driver.getTitle();
        Assert.assertEquals(title, "The Internet");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}