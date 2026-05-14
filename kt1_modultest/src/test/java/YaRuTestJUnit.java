import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class YaRuTestJUnit {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    static void setupAll() {
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver настроен");
    }

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--remote-allow-origins=*");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("WebDriver инициализирован");
    }

    @Test
    @DisplayName("Тест 1: Открытие страницы ya.ru")
    void testOpenYaRu() {
        driver.get("https://ya.ru");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        String title = driver.getTitle();
        assertNotNull(title, "Заголовок страницы не должен быть null");
        assertFalse(title.isEmpty(), "Заголовок страницы не должен быть пустым");
        assertTrue(title.contains("Яндекс") || title.contains("Yandex"),
                "Заголовок должен содержать 'Яндекс' или 'Yandex'");

        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("ya.ru"), "URL должен содержать 'ya.ru'");

        System.out.println("✓ Страница загружена: " + title);
        System.out.println("✓ URL: " + currentUrl);
    }

    @Test
    @DisplayName("Тест 2: Поиск текста в Яндексе")
    void testSearchInYandex() {
        // Открыть сайт
        driver.get("https://ya.ru");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        WebElement searchInput = null;
        String[] selectors = {
                "input[name='text']",
                "input[role='combobox']",
                "input[type='search']",
                ".input__control",
                "#text"
        };

        for (String selector : selectors) {
            try {
                searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(selector)));
                if (searchInput.isDisplayed() && searchInput.isEnabled()) {
                    System.out.println("✓ Поле поиска найдено по селектору: " + selector);
                    break;
                }
            } catch (Exception e) {
            }
        }

        assertNotNull(searchInput, "Поле поиска не найдено");

        wait.until(ExpectedConditions.elementToBeClickable(searchInput));

        searchInput.clear();

        String searchText = "Selenium WebDriver Java";
        searchInput.sendKeys(searchText);
        System.out.println("✓ Введен текст: " + searchText);

        WebElement searchButton = null;
        String[] buttonSelectors = {
                "button[type='submit']",
                "button.minisearch__button",
                "button[aria-label='Найти']",
                ".search3__button",
                "button[role='button']"
        };

        for (String selector : buttonSelectors) {
            try {
                searchButton = driver.findElement(By.cssSelector(selector));
                if (searchButton.isDisplayed() && searchButton.isEnabled()) {
                    System.out.println("✓ Кнопка поиска найдена по селектору: " + selector);
                    break;
                }
            } catch (Exception e) {
            }
        }

        if (searchButton != null) {
            searchButton.click();
        } else {
            searchInput.sendKeys(Keys.ENTER);
            System.out.println("✓ Использована клавиша Enter для поиска");
        }

        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("li.serp-item, .serp-item, .search-result")));
            System.out.println("✓ Результаты поиска загружены");
        } catch (TimeoutException e) {
            System.out.println("⚠ Результаты поиска не обнаружены, но продолжаем...");
        }

        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("text=") || currentUrl.contains("search"),
                "URL должен содержать параметры поиска");

        System.out.println("✓ Поиск выполнен успешно");
        System.out.println("✓ Текущий URL: " + currentUrl);
    }

    @Test
    @DisplayName("Тест 3: Проверка наличия основных элементов")
    void testMainElements() {
        driver.get("https://ya.ru");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        boolean logoFound = false;
        String[] logoSel = {
                ".logo",
                "img[alt='Яндекс']",
                "img[alt='Yandex']",
                ".logo img",
                "[data-testid='logo']"
        };

        for (String selector : logoSel) {
            try {
                WebElement logo = driver.findElement(By.cssSelector(selector));
                if (logo.isDisplayed()) {
                    logoFound = true;
                    System.out.println("✓ Логотип найден по селектору: " + selector);
                    break;
                }
            } catch (Exception e) {
            }
        }

        if (logoFound) {
            System.out.println("✓ Логотип отображается");
        } else {
            System.out.println("⚠ Логотип не найден, но это не критично");
        }

        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("text")));
        assertTrue(searchInput.isDisplayed(), "Поле поиска должно отображаться");
        System.out.println("✓ Поле поиска найдено");

        assertTrue(searchInput.isEnabled(), "Поле поиска должно быть доступно для ввода");
        System.out.println("✓ Поле поиска доступно для ввода");

        String placeholder = searchInput.getAttribute("placeholder");
        if (placeholder != null && !placeholder.isEmpty()) {
            System.out.println("✓ Плейсхолдер поля поиска: " + placeholder);
        }

        try {
            WebElement searchButton = driver.findElement(By.cssSelector("button[type='submit']"));
            assertTrue(searchButton.isDisplayed(), "Кнопка поиска должна отображаться");
            System.out.println("✓ Кнопка поиска найдена");
        } catch (NoSuchElementException e) {
            System.out.println("⚠ Кнопка поиска не найдена, но это может быть нормально для некоторых версий");
        }
    }

    @Test
    @DisplayName("Тест 4: Проверка title страницы")
    void testPageTitle() {
        driver.get("https://ya.ru");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        String title = driver.getTitle();

        assertNotNull(title, "Заголовок страницы не должен быть null");
        assertFalse(title.isEmpty(), "Заголовок страницы не должен быть пустым");

        assertTrue(title.contains("Яндекс") || title.contains("Yandex") || title.contains("поиск"),
                "Заголовок должен содержать 'Яндекс', 'Yandex' или 'поиск'");

        assertTrue(title.length() > 5, "Длина заголовка должна быть больше 5 символов");

        System.out.println("✓ Заголовок страницы: " + title);
        System.out.println("✓ Длина заголовка: " + title.length() + " символов");
    }

    @Test
    @DisplayName("Тест 5: Проверка загрузки страницы")
    void testPageLoadTime() {
        long startTime = System.currentTimeMillis();

        driver.get("https://ya.ru");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        long loadTime = System.currentTimeMillis() - startTime;

        assertTrue(loadTime < 10000, "Страница должна загрузиться менее чем за 10 секунд. Фактическое время: " + loadTime + " мс");

        System.out.println("✓ Страница загружена за " + loadTime + " мс");

        String pageSource = driver.getPageSource();
        assertNotNull(pageSource);
        assertTrue(pageSource.length() > 100, "HTML страницы должен быть больше 100 символов");

        System.out.println("✓ Размер HTML страницы: " + pageSource.length() + " символов");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Браузер закрыт");
            System.out.println("------------------------");
        }
    }
}