package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartItems = By.cssSelector(".cart-item");
    private final By cartItemTitle = By.cssSelector(".cart-item__title");
    private final By removeButtons = By.cssSelector(".cart-item__remove");
    private final By quantityInput = By.cssSelector(".cart-item__count-input");
    private final By emptyCartMessage = By.cssSelector(".cart-empty__title");
    private final By totalPrice = By.cssSelector(".cart-total__price");
    private final By checkoutButton = By.cssSelector(".cart__checkout");
    private final By clearCartButton = By.cssSelector(".cart__clear");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getCartItemsCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public boolean isCartEmpty() {
        try {
            WebElement emptyMessage = wait.until(ExpectedConditions.presenceOfElementLocated(emptyCartMessage));
            return emptyMessage.isDisplayed();
        } catch (Exception e) {
            return getCartItemsCount() == 0;
        }
    }

    public String getEmptyCartMessage() {
        try {
            return driver.findElement(emptyCartMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void removeItem(int index) {
        List<WebElement> removeBtns = driver.findElements(removeButtons);
        if (index < removeBtns.size()) {
            removeBtns.get(index).click();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void removeAllItems() {
        List<WebElement> removeBtns = driver.findElements(removeButtons);
        for (WebElement removeBtn : removeBtns) {
            removeBtn.click();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void updateQuantity(int index, int quantity) {
        List<WebElement> quantityInputs = driver.findElements(quantityInput);
        if (index < quantityInputs.size()) {
            WebElement input = quantityInputs.get(index);
            input.clear();
            input.sendKeys(String.valueOf(quantity));
            input.submit();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean isItemInCart(String itemTitle) {
        List<WebElement> titles = driver.findElements(cartItemTitle);
        return titles.stream()
                .anyMatch(title -> title.getText().toLowerCase().contains(itemTitle.toLowerCase()));
    }

    public void proceedToCheckout() {
        driver.findElement(checkoutButton).click();
    }
}