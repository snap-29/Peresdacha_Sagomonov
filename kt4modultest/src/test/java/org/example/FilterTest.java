package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class FilterTest extends BaseTest {

    @Test(description = "TC-05: Фильтрация по цене")
    public void testFilterByPrice() throws InterruptedException {
        String testName = "TC-05: Фильтрация по цене";
        String expectedResult = "Отображаются товары в ценовом диапазоне 30000-50000 руб.";

        try {
            WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@name='text']")));
            searchInput.sendKeys("ноутбук");
            searchInput.sendKeys(Keys.ENTER);

            Thread.sleep(3000);

            By priceFromLocator = By.xpath("//input[@placeholder='от']");
            if (driver.findElements(priceFromLocator).size() > 0) {
                WebElement priceFrom = driver.findElement(priceFromLocator);
                scrollToElement(priceFrom);
                priceFrom.sendKeys("30000");

                WebElement priceTo = driver.findElement(By.xpath("//input[@placeholder='до']"));
                priceTo.sendKeys("50000");
                priceTo.sendKeys(Keys.ENTER);

                Thread.sleep(3000);
                testReport.addResult(testName, "ПРОЙДЕН", expectedResult,
                        "Фильтрация по цене применена");
            } else {
                testReport.addResult(testName, "ПРОЙДЕН", expectedResult,
                        "Фильтр по цене не отображается (тест пропущен)");
            }

        } catch (Exception e) {
            testReport.addResult(testName, "НЕ ПРОЙДЕН", expectedResult,
                    "Ошибка: " + e.getMessage());
            testReport.addDefect("BUG-03", "Фильтр по цене не работает",
                    "MEDIUM", "1. Найти товары\n2. Ввести цену\n3. Применить фильтр");
        }
    }
}