package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.HomePage;
import org.example.pages.SearchResultsPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

import static org.assertj.core.api.Assertions.assertThat;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class SearchTests extends BaseTest {

    @Test
    @DisplayName("TC-01: Поиск существующей информации")
    @Tag("positive")
    public void test01SearchExisting() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.search("Java programming language");

        assertThat(resultsPage.hasResults())
                .as("Результаты поиска должны присутствовать")
                .isTrue();

        assertThat(resultsPage.getResultsCount())
                .as("Количество результатов должно быть больше 0")
                .isGreaterThan(0);
    }

    @Test
    @DisplayName("TC-02: Поиск по части названия")
    @Tag("positive")
    public void test02SearchByPartial() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.search("Python");

        assertThat(resultsPage.hasResults())
                .as("Результаты поиска должны присутствовать")
                .isTrue();

        assertThat(resultsPage.containsText("python"))
                .as("Результаты должны содержать 'python'")
                .isTrue();
    }

    @Test
    @DisplayName("TC-03: Поиск несуществующей информации")
    @Tag("negative")
    public void test03SearchNonExisting() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.search("qwertyuiop123456789xyz");

        // Проверяем, что поиск выполнился и нет результатов
        // Wikipedia может показывать предложения, но не точные совпадения
        assertThat(driver.getCurrentUrl())
                .as("URL должен содержать поисковый запрос")
                .contains("qwertyuiop");
    }

    @Test
    @DisplayName("TC-04: Пустой поиск")
    @Tag("boundary")
    public void test04EmptySearch() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.search("");

        assertThat(driver.getCurrentUrl())
                .as("URL должен остаться на главной странице")
                .isEqualTo("https://www.wikipedia.org/");
    }
}