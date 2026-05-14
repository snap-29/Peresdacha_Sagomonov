package org.example.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class TransactionPage extends BasePage {
    private final By expenseTab = By.xpath("//android.widget.TextView[@text='Расход']");
    private final By incomeTab = By.xpath("//android.widget.TextView[@text='Доход']");
    private final By amountField = By.id("com.financetracker.beta:id/amount_input");
    private final By categorySpinner = By.id("com.financetracker.beta:id/category_spinner");
    private final By saveButton = By.id("com.financetracker.beta:id/save_btn");
    private final By successMessage = By.id("com.financetracker.beta:id/success_snackbar");
    private final By errorMessage = By.id("com.financetracker.beta:id/error_text");

    public TransactionPage(AndroidDriver driver) {
        super(driver);
    }

    public void selectExpense() {
        waitAndClick(expenseTab);
    }

    public void selectIncome() {
        waitAndClick(incomeTab);
    }

    public void enterAmount(String amount) {
        sendKeys(amountField, amount);
    }

    public void selectCategory(String category) {
        waitAndClick(categorySpinner);
        By categoryOption = By.xpath("//android.widget.TextView[@text='" + category + "']");
        waitAndClick(categoryOption);
    }

    public void clickSave() {
        waitAndClick(saveButton);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public void addExpense(String amount, String category) {
        selectExpense();
        enterAmount(amount);
        selectCategory(category);
        clickSave();
    }

    public void addIncome(String amount, String category) {
        selectIncome();
        enterAmount(amount);
        selectCategory(category);
        clickSave();
    }
}