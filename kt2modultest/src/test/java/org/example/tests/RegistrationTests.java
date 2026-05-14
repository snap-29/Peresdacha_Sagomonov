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
public class RegistrationTests extends BaseTest {

    @Test
    @DisplayName("TC-07: Поиск - позитивный тест")
    @Tag("positive")
    public void test07PositiveSearch() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.search("Wikipedia");

        assertThat(resultsPage.hasResults())
                .as("Результаты поиска должны быть")
                .isTrue();

        assertThat(resultsPage.containsText("wikipedia"))
                .as("Результаты должны содержать слово 'wikipedia'")
                .isTrue();
    }

    @Test
    @DisplayName("TC-08: Поиск - проверка URL")
    @Tag("positive")
    public void test08SearchUrl() {
        HomePage homePage = new HomePage(driver);
        String searchQuery = "automation testing";
        SearchResultsPage resultsPage = homePage.search(searchQuery);

        assertThat(driver.getCurrentUrl())
                .as("URL должен содержать поисковый запрос")
                .contains(searchQuery.replace(" ", "%20"));
    }

    @Test
    @DisplayName("TC-09: Проверка главной страницы")
    @Tag("positive")
    public void test09HomePageTitle() {
        HomePage homePage = new HomePage(driver);

        assertThat(homePage.getTitle())
                .as("Заголовок главной страницы должен содержать Wikipedia")
                .contains("Wikipedia");
    }
}