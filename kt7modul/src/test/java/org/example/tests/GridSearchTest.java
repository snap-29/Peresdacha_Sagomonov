package org.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class GridSearchTest extends GridLoginTest {

    @Test(description = "Проверка поиска в Google")
    public void testGoogleSearch() {
        driver.get("https://www.google.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.name("q")));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.sendKeys(Keys.RETURN);

        wait.until(ExpectedConditions.not(ExpectedConditions.titleContains("Google")));

        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("selenium"),
                "Заголовок страницы должен содержать 'selenium'. Фактический заголовок: " + title);
    }

    @Test(description = "Проверка поиска в Wikipedia")
    public void testWikipediaNavigation() {
        driver.get("https://www.wikipedia.org");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("searchInput")));
        searchInput.sendKeys("Selenium");
        searchInput.sendKeys(Keys.RETURN);

        wait.until(ExpectedConditions.titleContains("Selenium"));

        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("selenium"),
                "Заголовок страницы должен содержать 'Selenium'. Фактический заголовок: " + title);
    }
}