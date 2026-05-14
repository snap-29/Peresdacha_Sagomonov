package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.example.pages.TransactionPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TransactionTest extends BaseTest {
    private MainPage mainPage;
    private TransactionPage transactionPage;

    @BeforeMethod
    public void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("test@example.com", "validPassword123");
        mainPage = new MainPage(driver);
        Assert.assertTrue(mainPage.isMainScreenLoaded(), "Не удалось войти");
    }

    @Test(description = "TC-04: Добавление расхода")
    public void testAddExpense() {
        String initialBalance = mainPage.getBalance();
        mainPage.clickAddTransaction();

        transactionPage = new TransactionPage(driver);
        transactionPage.addExpense("500", "Кафе");

        Assert.assertTrue(transactionPage.isSuccessMessageDisplayed(), "Нет сообщения об успехе");
        System.out.println("TC-04 passed: Expense added");
    }

    @Test(description = "TC-05: Добавление дохода")
    public void testAddIncome() {
        mainPage.clickAddTransaction();

        transactionPage = new TransactionPage(driver);
        transactionPage.addIncome("1000", "Зарплата");

        Assert.assertTrue(transactionPage.isSuccessMessageDisplayed(), "Нет сообщения об успехе");
        System.out.println("TC-05 passed: Income added");
    }

    @Test(description = "TC-06: Отрицательная сумма")
    public void testNegativeAmount() {
        mainPage.clickAddTransaction();

        transactionPage = new TransactionPage(driver);
        transactionPage.enterAmount("-100");
        transactionPage.selectExpense();
        transactionPage.selectCategory("Еда");
        transactionPage.clickSave();

        String error = transactionPage.getErrorMessage();
        Assert.assertTrue(error.contains("не может быть отрицательной") || error.contains("positive"),
                "Должна быть ошибка для отрицательной суммы");
        transactionPage.takeScreenshot("TC06_negativeAmount");
        System.out.println("TC-06 passed: Negative amount rejected");
    }

    @Test(description = "TC-07: Огромная сумма (граничное значение)")
    public void testLargeAmount() {
        mainPage.clickAddTransaction();

        transactionPage = new TransactionPage(driver);
        transactionPage.addExpense("9999999999", "Другое");

        boolean hasError = !transactionPage.isSuccessMessageDisplayed();
        Assert.assertTrue(hasError, "Приложение должно обрабатывать слишком большие суммы");
        transactionPage.takeScreenshot("TC07_largeAmount");
        System.out.println("TC-07 passed: Large amount handled");
    }
}