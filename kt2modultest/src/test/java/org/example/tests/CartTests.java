package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.HomePage;
import org.example.pages.SearchResultsPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

import static org.assertj.core.api.Assertions.assertThat;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class CartTests extends BaseTest {
    private HomePage homePage;

    @BeforeEach
    public void initPages() {
        homePage = new HomePage(driver);
    }

    @Test
    @DisplayName("TC-05: Поиск информации")
    @Tag("positive")
    public void test05SearchInformation() {
        SearchResultsPage resultsPage = homePage.search("Selenium WebDriver");

        assertThat(resultsPage.hasResults())
                .as("Результаты поиска должны присутствовать")
                .isTrue();

        assertThat(resultsPage.getFirstResultTitle())
                .as("Первый результат не должен быть пустым")
                .isNotEmpty();
    }

    @Test
    @DisplayName("TC-06: Поиск по нескольким запросам")
    @Tag("positive")
    public void test06SearchMultipleQueries() {
        // Первый поиск
        SearchResultsPage resultsPage1 = homePage.search("Java");
        assertThat(resultsPage1.hasResults())
                .as("Результаты поиска Java должны присутствовать")
                .isTrue();

        driver.navigate().back();

        // Второй поиск
        SearchResultsPage resultsPage2 = homePage.search("Python");
        assertThat(resultsPage2.hasResults())
                .as("Результаты поиска Python должны присутствовать")
                .isTrue();
    }
}