package org.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleSearchTest {

    @Test
    public void testGoogleSearch() {
        driver.get("https://www.google.com");

        // Находим поле поиска
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium Grid distributed testing");
        searchBox.sendKeys(Keys.ENTER);

        // Проверяем, что результаты поиска отобразились
        Assert.assertTrue(driver.getTitle().contains("Selenium Grid"),
                "Page title does not contain expected text");

        System.out.println("Search test completed successfully on " + browserName);
    }

    @Test
    public void testGoogleTitle() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Google"), "Title should contain 'Google'");
        System.out.println("Title verification passed on " + browserName);
    }
}