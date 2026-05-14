package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TestReport {
    private static TestReport instance;
    private List<TestResult> results;
    private List<Defect> defects;

    private TestReport() {
        results = new ArrayList<>();
        defects = new ArrayList<>();
    }

    public static TestReport getInstance() {
        if (instance == null) {
            instance = new TestReport();
        }
        return instance;
    }

    public void addResult(String testName, String status, String expectedResult, String actualResult) {
        TestResult result = new TestResult(testName, status, expectedResult, actualResult);
        results.add(result);
        log("Тест: " + testName + " - " + status);
    }

    public void addDefect(String id, String description, String severity, String stepsToReproduce) {
        Defect defect = new Defect(id, description, severity, stepsToReproduce);
        defects.add(defect);
        log("Дефект: " + id + " - " + description);
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }

    public void saveReport() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = "test_report_" + timestamp + ".html";

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("<html><head><title>Отчет о тестировании</title>");
            writer.println("<style>");
            writer.println("body { font-family: Arial; margin: 20px; }");
            writer.println(".passed { color: green; }");
            writer.println(".failed { color: red; }");
            writer.println(".critical { color: red; font-weight: bold; }");
            writer.println(".high { color: orange; }");
            writer.println(".medium { color: blue; }");
            writer.println("table { border-collapse: collapse; width: 100%; }");
            writer.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
            writer.println("th { background-color: #f2f2f2; }");
            writer.println("</style></head><body>");

            writer.println("<h1>Отчет о тестировании Яндекс.Маркет</h1>");
            writer.println("<p>Дата: " + LocalDateTime.now() + "</p>");

            writer.println("<h2>Результаты тестов</h2>");
            writer.println("<table><tr><th>Тест</th><th>Статус</th><th>Ожидаемый результат</th><th>Фактический результат</th></tr>");
            for (TestResult result : results) {
                String statusClass = result.status.equals("ПРОЙДЕН") ? "passed" : "failed";
                writer.println("<tr>");
                writer.println("<td>" + result.testName + "</td>");
                writer.println("<td class='" + statusClass + "'>" + result.status + "</td>");
                writer.println("<td>" + result.expectedResult + "</td>");
                writer.println("<td>" + result.actualResult + "</td>");
                writer.println("</tr>");
            }
            writer.println("</table>");

            writer.println("<h2>Обнаруженные дефекты</h2>");
            if (defects.isEmpty()) {
                writer.println("<p>Критических дефектов не обнаружено</p>");
            } else {
                writer.println("<table><tr><th>ID</th><th>Описание</th><th>Серьезность</th><th>Шаги воспроизведения</th></tr>");
                for (Defect defect : defects) {
                    String severityClass = defect.severity.toLowerCase();
                    writer.println("<tr>");
                    writer.println("<td>" + defect.id + "</td>");
                    writer.println("<td>" + defect.description + "</td>");
                    writer.println("<td class='" + severityClass + "'>" + defect.severity + "</td>");
                    writer.println("<td>" + defect.stepsToReproduce + "</td>");
                    writer.println("</tr>");
                }
                writer.println("</table>");
            }

            writer.println("<h2>Рекомендации</h2>");
            writer.println("<ul>");
            writer.println("<li>Обновить селекторы для динамических элементов</li>");
            writer.println("<li>Добавить атрибуты data-testid для стабильности тестов</li>");
            writer.println("<li>Увеличить таймауты для асинхронной загрузки</li>");
            writer.println("<li>Внедрить Page Object Model для лучшей поддерживаемости</li>");
            writer.println("</ul>");

            writer.println("</body></html>");

            System.out.println("Отчет сохранен: " + filename);
        } catch (IOException e) {
            System.err.println("Ошибка сохранения отчета: " + e.getMessage());
        }
    }

    private static class TestResult {
        String testName, status, expectedResult, actualResult;
        TestResult(String testName, String status, String expectedResult, String actualResult) {
            this.testName = testName;
            this.status = status;
            this.expectedResult = expectedResult;
            this.actualResult = actualResult;
        }
    }

    private static class Defect {
        String id, description, severity, stepsToReproduce;
        Defect(String id, String description, String severity, String stepsToReproduce) {
            this.id = id;
            this.description = description;
            this.severity = severity;
            this.stepsToReproduce = stepsToReproduce;
        }
    }
}