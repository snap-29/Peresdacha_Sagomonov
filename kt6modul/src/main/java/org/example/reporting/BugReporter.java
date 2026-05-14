package org.example.reporting;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BugReporter {
    private static final String BUG_REPORT_FILE = "bug-reports.txt";

    public static void logBug(String title, String stepsToReproduce, String expected, String actual, String severity) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BUG_REPORT_FILE, true))) {
            writer.write("=== ОШИБКА ===");
            writer.newLine();
            writer.write("Время: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.newLine();
            writer.write("Название: " + title);
            writer.newLine();
            writer.write("Шаги: " + stepsToReproduce);
            writer.newLine();
            writer.write("Ожидаемый результат: " + expected);
            writer.newLine();
            writer.write("Фактический результат: " + actual);
            writer.newLine();
            writer.write("Серьёзность: " + severity);
            writer.newLine();
            writer.write("Причина: возможно, неправильный локатор или отсутствие элемента в иерархии");
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Не удалось записать отчёт об ошибке: " + e.getMessage());
        }
    }
}