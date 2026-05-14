package org.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class GridDynamicElementsTest extends GridLoginTest {

    @Test(description = "Test dynamic loading elements")
    public void testDynamicLoading() {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        WebElement startButton = driver.findElement(By.cssSelector("#start button"));
        startButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement finishMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );

        Assert.assertTrue(finishMessage.isDisplayed());
        Assert.assertTrue(finishMessage.getText().contains("Hello World"));
    }

    @Test(description = "Test dynamic controls")
    public void testDynamicControls() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebElement checkbox = driver.findElement(By.cssSelector("#checkbox-example input"));
        Assert.assertTrue(checkbox.isDisplayed());

        WebElement removeButton = driver.findElement(By.cssSelector("#checkbox-example button"));
        removeButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );

        Assert.assertTrue(message.getText().contains("gone"));
    }
}