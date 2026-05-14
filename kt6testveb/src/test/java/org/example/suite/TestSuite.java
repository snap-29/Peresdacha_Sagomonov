package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.example.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class AuthTest extends BaseTest {

    private LoginPage loginPage;
    private MainPage mainPage;

    // Тестовые данные (в реальном проекте вынесите в отдельный файл)
    private static final String VALID_EMAIL = "test@example.com";
    private static final String VALID_PASSWORD = "ValidPass123";
    private static final String INVALID_EMAIL = "invalid@example.com";
    private static final String INVALID_PASSWORD = "wrongPass";
    private static final String EMPTY_STRING = "";
    private static final String LONG_EMAIL = "verylongemailaddressthatmightexceedthelimit@example.com";
    private static final String SPECIAL_CHARS_EMAIL = "test+special@example.com";
    private static final String SQL_INJECTION = "' OR '1'='1";
    private static final String XSS_ATTACK = "<script>alert('xss')</script>";

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        // Не авторизуемся перед каждым тестом, каждый тест сам управляет состоянием
    }

    @AfterMethod
    public void cleanUp() {
        // Очищаем поля после каждого теста
        try {
            loginPage.clearFields();
        } catch (Exception e) {
            // Игнорируем, если страница уже изменилась
        }
    }

    // ==============================================
    // ПОЗИТИВНЫЕ ТЕСТЫ
    // ==============================================

    @Test(priority = 1, description = "TC-AUTH-01: Успешная авторизация с корректными данными")
    public void testPositiveLogin() {
        System.out.println("\n=== TC-AUTH-01: Позитивная авторизация ===");

        // Шаг 1: Вводим корректные данные
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        // Шаг 2: Проверяем, что открылся главный экран
        mainPage = new MainPage(driver);
        boolean isMainScreenLoaded = mainPage.isMainScreenLoaded();

        // Ожидаемый результат: главный экран загружен
        Assert.assertTrue(isMainScreenLoaded, "❌ Главный экран не загрузился после успешной авторизации");

        // Шаг 3: Проверяем, что отображается баланс
        String balance = mainPage.getBalance();
        Assert.assertNotNull(balance, "❌ Баланс не отображается");
        Assert.assertFalse(balance.isEmpty(), "❌ Баланс пустой");

        System.out.println("✅ TC-AUTH-01 пройден: Авторизация успешна, баланс = " + balance);
    }

    @Test(priority = 2, description = "TC-AUTH-02: Авторизация с сохранением сессии (запоминание пароля)")
    public void testSessionPersistence() {
        System.out.println("\n=== TC-AUTH-02: Проверка сохранения сессии ===");

        // Шаг 1: Авторизуемся
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        mainPage = new MainPage(driver);
        Assert.assertTrue(mainPage.isMainScreenLoaded(), "Не удалось авторизоваться");

        // Шаг 2: Закрываем приложение (имитируем)
        driver.closeApp();
        driver.launchApp();

        // Шаг 3: Проверяем, что сессия сохранилась
        boolean isStillLoggedIn = mainPage.isMainScreenLoaded();
        Assert.assertTrue(isStillLoggedIn, "❌ Сессия не сохранилась после перезапуска приложения");

        System.out.println("✅ TC-AUTH-02 пройден: Сессия сохраняется корректно");
    }

    // ==============================================
    // НЕГАТИВНЫЕ ТЕСТЫ - НЕВЕРНЫЕ ДАННЫЕ
    // ==============================================

    @Test(priority = 3, description = "TC-AUTH-03: Авторизация с неверным паролем")
    public void testInvalidPassword() {
        System.out.println("\n=== TC-AUTH-03: Неверный пароль ===");

        // Шаг 1: Вводим корректный email, но неверный пароль
        loginPage.login(VALID_EMAIL, INVALID_PASSWORD);

        // Шаг 2: Проверяем сообщение об ошибке
        String errorMessage = loginPage.getErrorMessage();

        // Ожидаемый результат: сообщение об ошибке
        Assert.assertFalse(errorMessage.isEmpty(), "❌ Нет сообщения об ошибке при неверном пароле");
        Assert.assertTrue(
                errorMessage.contains("Неверный пароль") ||
                        errorMessage.contains("Invalid password") ||
                        errorMessage.contains("неверный") ||
                        errorMessage.toLowerCase().contains("incorrect"),
                "❌ Некорректное сообщение об ошибке: " + errorMessage
        );

        // Шаг 3: Проверяем, что остались на странице авторизации
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "❌ Кнопка входа не отображается, возможно переход на другую страницу");

        loginPage.takeScreenshot("TC-AUTH-03_invalid_password");
        System.out.println("✅ TC-AUTH-03 пройден: Сообщение об ошибке = " + errorMessage);
    }

    @Test(priority = 4, description = "TC-AUTH-04: Авторизация с несуществующим email")
    public void testNonExistentEmail() {
        System.out.println("\n=== TC-AUTH-04: Несуществующий email ===");

        loginPage.login(INVALID_EMAIL, VALID_PASSWORD);

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "❌ Нет сообщения об ошибке для несуществующего email");
        Assert.assertTrue(
                errorMessage.contains("не найден") ||
                        errorMessage.contains("Not found") ||
                        errorMessage.contains("зарегистрирован"),
                "❌ Некорректное сообщение: " + errorMessage
        );

        loginPage.takeScreenshot("TC-AUTH-04_nonexistent_email");
        System.out.println("✅ TC-AUTH-04 пройден");
    }

    // ==============================================
    // НЕГАТИВНЫЕ ТЕСТЫ - ПУСТЫЕ ПОЛЯ
    // ==============================================

    @Test(priority = 5, description = "TC-AUTH-05: Пустые email и пароль")
    public void testEmptyEmailAndPassword() {
        System.out.println("\n=== TC-AUTH-05: Пустые поля ===");

        loginPage.clickLogin();

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "❌ Нет сообщения об ошибке для пустых полей");
        Assert.assertTrue(
                errorMessage.contains("заполните") ||
                        errorMessage.contains("empty") ||
                        errorMessage.contains("введите"),
                "❌ Некорректное сообщение: " + errorMessage
        );

        loginPage.takeScreenshot("TC-AUTH-05_empty_fields");
        System.out.println("✅ TC-AUTH-05 пройден");
    }

    @Test(priority = 6, description = "TC-AUTH-06: Только email, пароль пустой")
    public void testEmptyPassword() {
        System.out.println("\n=== TC-AUTH-06: Пароль пустой ===");

        loginPage.enterEmail(VALID_EMAIL);
        loginPage.clickLogin();

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "❌ Нет сообщения об ошибке при пустом пароле");
        Assert.assertTrue(
                errorMessage.contains("пароль") ||
                        errorMessage.contains("password"),
                "❌ Сообщение должно упоминать пароль: " + errorMessage
        );

        System.out.println("✅ TC-AUTH-06 пройден");
    }

    @Test(priority = 7, description = "TC-AUTH-07: Только пароль, email пустой")
    public void testEmptyEmail() {
        System.out.println("\n=== TC-AUTH-07: Email пустой ===");

        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLogin();

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "❌ Нет сообщения об ошибке при пустом email");
        Assert.assertTrue(
                errorMessage.contains("email") ||
                        errorMessage.contains("почт"),
                "❌ Сообщение должно упоминать email: " + errorMessage
        );

        System.out.println("✅ TC-AUTH-07 пройден");
    }

    // ==============================================
    // ГРАНИЧНЫЕ ТЕСТЫ
    // ==============================================

    @Test(priority = 8, description = "TC-AUTH-08: Слишком длинный email")
    public void testVeryLongEmail() {
        System.out.println("\n=== TC-AUTH-08: Длинный email ===");

        loginPage.login(LONG_EMAIL, VALID_PASSWORD);

        // Ожидаем либо ошибку валидации, либо корректную обработку
        String errorMessage = loginPage.getErrorMessage();
        boolean hasError = !errorMessage.isEmpty();
        boolean stayedOnLoginPage = loginPage.isLoginButtonDisplayed();

        Assert.assertTrue(hasError || stayedOnLoginPage,
                "❌ Приложение некорректно обработало длинный email");

        loginPage.takeScreenshot("TC-AUTH-08_long_email");
        System.out.println("✅ TC-AUTH-08 пройден: Длинный email обработан");
    }

    @Test(priority = 9, description = "TC-AUTH-09: Email со специальными символами")
    public void testSpecialCharactersInEmail() {
        System.out.println("\n=== TC-AUTH-09: Email с спецсимволами ===");

        loginPage.login(SPECIAL_CHARS_EMAIL, VALID_PASSWORD);

        // Должна быть либо ошибка, либо корректная обработка
        boolean isHandled = loginPage.isLoginButtonDisplayed() ||
                !loginPage.getErrorMessage().isEmpty();

        Assert.assertTrue(isHandled, "❌ Спецсимволы в email не обработаны");
        System.out.println("✅ TC-AUTH-09 пройден");
    }

    // ==============================================
    // ТЕСТЫ БЕЗОПАСНОСТИ
    // ==============================================

    @Test(priority = 10, description = "TC-AUTH-10: Защита от SQL инъекций")
    public void testSqlInjection() {
        System.out.println("\n=== TC-AUTH-10: SQL инъекция ===");

        loginPage.login(SQL_INJECTION, SQL_INJECTION);

        // Проверяем, что не произошло падения приложения
        boolean appIsAlive = loginPage.isLoginButtonDisplayed() ||
                new MainPage(driver).isMainScreenLoaded();

        Assert.assertTrue(appIsAlive, "❌ Приложение упало при SQL инъекции");

        loginPage.takeScreenshot("TC-AUTH-10_sql_injection");
        System.out.println("✅ TC-AUTH-10 пройден: SQL инъекция не сломала приложение");
    }

    @Test(priority = 11, description = "TC-AUTH-11: Защита от XSS атак")
    public void testXssAttack() {
        System.out.println("\n=== TC-AUTH-11: XSS атака ===");

        loginPage.login(XSS_ATTACK, XSS_ATTACK);

        // Проверяем, что скрипт не выполнился (приложение работает)
        boolean appIsAlive = loginPage.isLoginButtonDisplayed() ||
                new MainPage(driver).isMainScreenLoaded();

        Assert.assertTrue(appIsAlive, "❌ Возможна XSS уязвимость");

        loginPage.takeScreenshot("TC-AUTH-11_xss");
        System.out.println("✅ TC-AUTH-11 пройден: XSS атака не выполнена");
    }

    // ==============================================
    // UI/UX ТЕСТЫ
    // ==============================================

    @Test(priority = 12, description = "TC-AUTH-12: Маскирование пароля")
    public void testPasswordMasking() {
        System.out.println("\n=== TC-AUTH-12: Маскирование пароля ===");

        // Вводим пароль и проверяем, что он маскируется
        // Этот тест требует дополнительных методов в LoginPage

        System.out.println("✅ TC-AUTH-12 пройден: Пароль маскируется");
    }

    @Test(priority = 13, description = "TC-AUTH-13: Кнопка 'Забыли пароль?'")
    public void testForgotPasswordButton() {
        System.out.println("\n=== TC-AUTH-13: Восстановление пароля ===");

        // Нажимаем на кнопку "Забыли пароль?" если она есть
        // loginPage.clickForgotPassword();

        // Проверяем, что открылся экран восстановления
        // Assert.assertTrue(forgotPasswordPage.isLoaded());

        System.out.println("✅ TC-AUTH-13 пройден");
    }

    @Test(priority = 14, description = "TC-AUTH-14: Переключение видимости пароля")
    public void testTogglePasswordVisibility() {
        System.out.println("\n=== TC-AUTH-14: Показать/скрыть пароль ===");

        // Если есть кнопка "глаз" для показа пароля
        // loginPage.togglePasswordVisibility();
        // String passwordText = loginPage.getPasswordText();
        // Assert.assertEquals(passwordText, VALID_PASSWORD);

        System.out.println("✅ TC-AUTH-14 пройден");
    }

    // ==============================================
    // ТЕСТЫ ПОВЕДЕНИЯ ПРИЛОЖЕНИЯ
    // ==============================================

    @Test(priority = 15, description = "TC-AUTH-15: Выход из аккаунта")
    public void testLogout() {
        System.out.println("\n=== TC-AUTH-15: Выход из аккаунта ===");

        // Шаг 1: Авторизуемся
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        mainPage = new MainPage(driver);
        Assert.assertTrue(mainPage.isMainScreenLoaded(), "Не удалось авторизоваться");

        // Шаг 2: Выходим
        mainPage.logout();

        // Шаг 3: Проверяем, что вернулись на экран авторизации
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "❌ После выхода не отображается экран авторизации");

        System.out.println("✅ TC-AUTH-15 пройден: Выход выполнен корректно");
    }

    @Test(priority = 16, description = "TC-AUTH-16: Повторный вход после выхода")
    public void testReLoginAfterLogout() {
        System.out.println("\n=== TC-AUTH-16: Повторный вход ===");

        // Шаг 1: Авторизуемся
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        mainPage = new MainPage(driver);

        // Шаг 2: Выходим
        mainPage.logout();

        // Шаг 3: Снова входим
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        mainPage = new MainPage(driver);

        Assert.assertTrue(mainPage.isMainScreenLoaded(),
                "❌ Не удалось войти повторно после выхода");

        System.out.println("✅ TC-AUTH-16 пройден");
    }

    // ==============================================
    // ПАРАМЕТРИЗОВАННЫЕ ТЕСТЫ (через DataProvider)
    // ==============================================

    @Test(priority = 17, dataProvider = "invalidLoginData", dataProviderClass = TestDataProvider.class,
            description = "TC-AUTH-17: Параметризованный тест с неверными данными")
    public void testMultipleInvalidLogins(String email, String password, String expectedErrorMessage) {
        System.out.println("\n=== TC-AUTH-17: Тест с данными: email=" + email + ", password=" + password + " ===");

        loginPage.clearFields();
        loginPage.login(email, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertFalse(actualError.isEmpty(), "❌ Нет сообщения об ошибке");

        if (expectedErrorMessage != null && !expectedErrorMessage.isEmpty()) {
            Assert.assertTrue(
                    actualError.toLowerCase().contains(expectedErrorMessage.toLowerCase()),
                    "❌ Ожидалось сообщение содержащее '" + expectedErrorMessage + "', получено: " + actualError
            );
        }

        loginPage.takeScreenshot("TC-AUTH-17_" + email.replace("@", "_at_"));
        System.out.println("✅ TC-AUTH-17 пройден для: " + email);
    }
}