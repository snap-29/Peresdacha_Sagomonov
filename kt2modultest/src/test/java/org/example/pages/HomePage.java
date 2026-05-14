package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы для Wikipedia
    private final By searchInput = By.id("searchInput");
    private final By searchButton = By.cssSelector("button[type='submit']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public SearchResultsPage search(String query) {
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        searchField.clear();
        searchField.sendKeys(query);
        searchField.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(2000); // Ждем загрузки результатов
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return new SearchResultsPage(driver);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}