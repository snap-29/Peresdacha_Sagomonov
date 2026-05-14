package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test(description = "TC-08: Поворот экрана")
    public void testScreenRotation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail("test@example.com");
        loginPage.enterPassword("password123");

        driver.rotate(org.openqa.selenium.ScreenOrientation.LANDSCAPE);

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Кнопка входа не отображается после поворота");
        loginPage.takeScreenshot("TC08_rotation_landscape");

        driver.rotate(org.openqa.selenium.ScreenOrientation.PORTRAIT);
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Кнопка входа не отображается после возврата");

        System.out.println("✅ TC-08 passed: Screen rotation works");
    }

    @Test(description = "TC-09: Сворачивание и восстановление приложения")
    public void testBackgroundAndForeground() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("test@example.com", "validPassword123");

        MainPage mainPage = new MainPage(driver);
        String balanceBefore = mainPage.getBalance();

        driver.runAppInBackground(5);

        String balanceAfter = mainPage.getBalance();
        Assert.assertEquals(balanceAfter, balanceBefore, "Баланс изменился после фона");

        System.out.println("✅ TC-09 passed: App restores state correctly");
    }
}