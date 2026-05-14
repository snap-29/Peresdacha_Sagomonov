package org.example.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MainPage extends BasePage {
    private final By balanceText = By.id("com.financetracker.beta:id/balance_amount");
    private final By addTransactionButton = By.id("com.financetracker.beta:id/add_fab");
    private final By historyList = By.id("com.financetracker.beta:id/transactions_list");
    private final By menuButton = By.id("com.financetracker.beta:id/menu_btn");
    private final By logoutButton = By.xpath("//android.widget.TextView[@text='Выйти']");

    public MainPage(AndroidDriver driver) {
        super(driver);
    }

    public String getBalance() {
        return getText(balanceText);
    }

    public void clickAddTransaction() {
        waitAndClick(addTransactionButton);
    }

    public boolean isHistoryListDisplayed() {
        return isDisplayed(historyList);
    }

    public boolean isMainScreenLoaded() {
        return isDisplayed(balanceText);
    }

    public void logout() {
        waitAndClick(menuButton);
        waitAndClick(logoutButton);
    }
}