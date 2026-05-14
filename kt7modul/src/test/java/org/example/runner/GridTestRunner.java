package org.example.runner;

import org.example.grid.GridSetupHelper;
import org.testng.TestNG;

import java.util.ArrayList;
import java.util.List;

public class GridTestRunner {

    public static void main(String[] args) {
        System.out.println("=== Selenium Grid Test Runner ===");

        // Проверка статуса Grid
        GridSetupHelper.printGridStatus();

        if (!GridSetupHelper.isHubRunning()) {
            System.err.println("\nОшибка: Selenium Grid Hub не запущен!");
            System.err.println("Пожалуйста, запустите Grid перед выполнением тестов:");
            System.err.println("1. java -jar selenium-server.jar hub");
            System.err.println("2. java -jar selenium-server.jar node --detect-drivers");
            System.err.println("\nИли используйте Docker: docker-compose up -d");
            return;
        }

        GridSetupHelper.waitForHub(10);

        System.out.println("\nЗапуск тестов на Selenium Grid...");
        TestNG testng = new TestNG();
        List<String> suites = new ArrayList<>();
        suites.add("src/test/resources/testng-grid.xml");
        testng.setTestSuites(suites);
        testng.run();

        System.out.println("\nТестирование завершено. Отчет сгенерирован в папке test-output/");
    }
}