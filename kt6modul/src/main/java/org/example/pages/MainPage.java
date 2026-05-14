package org.example.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class MainPage {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private final By searchField = By.id("org.wikipedia.beta:id/search_container");
    private final By searchTextInput = By.id("org.wikipedia.beta:id/search_src_text");
    private final By firstResult = By.xpath("//android.widget.TextView[@resource-id='org.wikipedia.beta:id/page_list_item_title']");
    private final By overflowMenu = By.id("org.wikipedia.beta:id/menu_overflow_button");

    public MainPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
    }

    public void searchFor(String query) {
        clickSearch();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchTextInput));
        input.sendKeys(query);
        driver.executeScript("mobile: performEditorAction", Map.of("action", "search"));
    }

    public void openFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }

    public boolean isSearchResultDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(firstResult)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(overflowMenu)).click();
    }

    public String getFirstResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstResult)).getText();
    }
}