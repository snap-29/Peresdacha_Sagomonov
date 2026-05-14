package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы для Wikipedia результатов
    private final By resultsContainer = By.id("mw-content-text");
    private final By resultItems = By.cssSelector("div.mw-search-result-heading, .searchresult");
    private final By noResultsMessage = By.cssSelector(".mw-search-nonefound");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean hasResults() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(resultsContainer));

            // Проверяем наличие сообщения "нет результатов"
            List<WebElement> noResults = driver.findElements(noResultsMessage);
            if (!noResults.isEmpty()) {
                return false;
            }

            // Проверяем наличие результатов
            List<WebElement> results = driver.findElements(resultItems);
            return !results.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public int getResultsCount() {
        try {
            return driver.findElements(resultItems).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean containsText(String text) {
        String pageSource = driver.getPageSource().toLowerCase();
        return pageSource.contains(text.toLowerCase());
    }

    public String getFirstResultTitle() {
        try {
            WebElement firstResult = driver.findElements(resultItems).get(0);
            return firstResult.getText();
        } catch (Exception e) {
            return "";
        }
    }
}