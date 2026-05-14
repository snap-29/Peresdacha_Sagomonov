package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class SearchTest extends BaseTest {

    @Test(description = "TC-01: Поиск существующего товара")
    public void testSearchExistingProduct() throws InterruptedException {
        System.out.println("=== Запуск TC-01: Поиск существующего товара ===");

        By[] searchSelectors = {
                By.xpath("//input[@name='text']"),
                By.xpath("//input[@placeholder='Я ищу']"),
                By.cssSelector("input[data-testid='search-input']"),
                By.cssSelector("[role='search'] input")
        };

        WebElement searchInput = null;
        for (By selector : searchSelectors) {
            try {
                searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(selector));
                if (searchInput.isDisplayed()) {
                    System.out.println("Поисковое поле найдено");
                    break;
                }
            } catch (Exception e) {
            }
        }

        Assert.assertNotNull(searchInput, "Поле поиска не найдено");

        searchInput.clear();
        searchInput.sendKeys("ноутбук");
        Thread.sleep(1000);
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
        waitForPageLoad();

        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL после поиска: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("text=ноутбук") || currentUrl.contains("search"),
                "Не удалось выполнить поиск");

        By[] resultSelectors = {
                By.cssSelector("[data-autotest-id='product-snippet']"),
                By.cssSelector("article"),
                By.cssSelector("[data-zone-name='search-results'] article"),
                By.xpath("//div[contains(@data-apiary-widget-name, 'SearchResults')]//article")
        };

        List<WebElement> results = null;
        for (By selector : resultSelectors) {
            try {
                Thread.sleep(2000);
                results = driver.findElements(selector);
                if (results != null && !results.isEmpty()) {
                    System.out.println("Найдено результатов: " + results.size());
                    break;
                }
            } catch (Exception e) {
            }
        }

        Assert.assertTrue(results != null && !results.isEmpty(), "Результаты поиска не найдены");
        System.out.println("TC-01 пройден успешно");
    }

    @Test(description = "TC-02: Поиск по несуществующему товару")
    public void testSearchNonExistingProduct() throws InterruptedException {
        System.out.println("=== Запуск TC-02: Поиск несуществующего товара ===");

        By searchInputLocator = By.xpath("//input[@name='text']");
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(searchInputLocator));

        String nonExistingProduct = "xz123lkjasdf789";
        searchInput.clear();
        searchInput.sendKeys(nonExistingProduct);
        Thread.sleep(1000);
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(5000);

        By[] noResultsSelectors = {
                By.xpath("//div[contains(text(), 'Ничего не нашлось')]"),
                By.xpath("//h1[contains(text(), 'Ничего не нашлось')]"),
                By.xpath("//div[contains(text(), 'ничего не нашли')]"),
                By.xpath("//div[contains(@class, 'empty')]")
        };

        boolean noResultsFound = false;
        for (By selector : noResultsSelectors) {
            try {
                WebElement message = driver.findElement(selector);
                if (message.isDisplayed()) {
                    noResultsFound = true;
                    System.out.println("Найдено сообщение: " + message.getText());
                    break;
                }
            } catch (Exception e) {
            }
        }

        if (!noResultsFound) {
            By resultsSelector = By.cssSelector("[data-autotest-id='product-snippet']");
            List<WebElement> results = driver.findElements(resultsSelector);
            if (results.isEmpty()) {
                noResultsFound = true;
                System.out.println("Результатов не найдено");
            }
        }

        Assert.assertTrue(noResultsFound, "Не найдено сообщение об отсутствии результатов");
        System.out.println("TC-02 пройден успешно");
    }

    @Test(description = "Поиск с пустым запросом")
    public void testSearchEmptyQuery() throws InterruptedException {
        System.out.println("=== Тест: Поиск с пустым запросом ===");

        By searchInputLocator = By.xpath("//input[@name='text']");
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(searchInputLocator));
        searchInput.clear();
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL после пустого поиска: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("market.yandex.ru"), "URL не соответствует ожидаемому");
        System.out.println("Поиск с пустым запросом обработан корректно");
    }
}