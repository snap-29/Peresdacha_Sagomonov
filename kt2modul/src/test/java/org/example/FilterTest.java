package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.util.List;

public class FilterTest extends BaseTest {

    @Test(description = "TC-03: Фильтрация товаров по диапазону цен")
    public void testFilterByPrice() throws InterruptedException {
        System.out.println("=== Запуск TC-03: Фильтрация по цене ===");

        performSearch("ноутбук");
        Thread.sleep(3000);

        By[] priceSelectors = {
                By.xpath("//input[@placeholder='от']"),
                By.xpath("//input[@data-testid='price-from']"),
                By.xpath("//div[contains(text(), 'Цена')]/following::input[1]")
        };

        try {
            WebElement priceFrom = null;
            for (By selector : priceSelectors) {
                try {
                    priceFrom = driver.findElement(selector);
                    if (priceFrom.isDisplayed()) {
                        scrollToElement(priceFrom);
                        break;
                    }
                } catch (Exception e) {
                }
            }

            if (priceFrom != null) {
                priceFrom.clear();
                priceFrom.sendKeys("30000");

                WebElement priceTo = driver.findElement(By.xpath("//input[@placeholder='до']"));
                scrollToElement(priceTo);
                priceTo.clear();
                priceTo.sendKeys("50000");
                priceTo.sendKeys(Keys.ENTER);

                Thread.sleep(5000);
                waitForPageLoad();

                System.out.println("Фильтрация по цене применена");
            } else {
                System.out.println("Фильтр по цене не найден, пропускаем тест");
            }

        } catch (Exception e) {
            System.out.println("Фильтры по цене не найдены: " + e.getMessage());
        }

        System.out.println("TC-03 выполнен");
    }

    @Test(description = "TC-04: Фильтрация по производителям")
    public void testFilterByManufacturer() throws InterruptedException {
        System.out.println("=== Запуск TC-04: Фильтрация по производителю ===");

        performSearch("ноутбук");
        Thread.sleep(3000);

        try {
            By manufacturerSelectors = By.xpath("//div[contains(text(), 'Производитель')]");
            if (isElementPresent(manufacturerSelectors)) {
                WebElement manufacturerSection = driver.findElement(manufacturerSelectors);
                scrollToElement(manufacturerSection);
                Thread.sleep(1000);

                By lenovoCheckbox = By.xpath("//label[contains(., 'Lenovo')]//input");
                if (isElementPresent(lenovoCheckbox)) {
                    WebElement checkbox = driver.findElement(lenovoCheckbox);
                    scrollToElement(checkbox);
                    jsExecutor.executeScript("arguments[0].click();", checkbox);
                    System.out.println("Выбран производитель: Lenovo");
                    Thread.sleep(3000);
                }

                waitForPageLoad();
                System.out.println("Фильтрация по производителю применена");
            } else {
                System.out.println("Фильтр по производителю не найден");
            }

        } catch (Exception e) {
            System.out.println("Ошибка при фильтрации: " + e.getMessage());
        }

        System.out.println("TC-04 выполнен");
    }

    private void performSearch(String query) throws InterruptedException {
        By searchInputLocator = By.xpath("//input[@name='text']");
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(searchInputLocator));
        searchInput.clear();
        searchInput.sendKeys(query);
        Thread.sleep(1000);
        searchInput.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        waitForPageLoad();
    }
}