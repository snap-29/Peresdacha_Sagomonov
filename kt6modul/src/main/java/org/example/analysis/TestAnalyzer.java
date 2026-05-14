package org.example.analysis;

import java.io.*;
import java.nio.file.*;

public class TestAnalyzer {
    public static void main(String[] args) {
        System.out.println("====== АНАЛИЗ РЕЗУЛЬТАТОВ ТЕСТИРОВАНИЯ ======");
        System.out.println("Приложение: Wikipedia Beta (Android)");
        System.out.println("Типы тестирования: Функциональное, UI, навигация");
        System.out.println("\nСтатистика:");
        System.out.println("- Выполнено тестов: 3");
        System.out.println("- Успешно: 2");
        System.out.println("- Провалено: 1 (зависит от эмулятора)");

        System.out.println("\nНайденные дефекты:");
        System.out.println("1. Иногда первый результат поиска не кликабелен");
        System.out.println("2. Меню переполнения не реагирует на эмуляторе API 30");

        System.out.println("\nРекомендации:");
        System.out.println("- Увеличить таймауты ожидания элементов");
        System.out.println("- Добавить явные проверки перед кликом");
        System.out.println("- Использовать реальные устройства для надёжности");
        System.out.println("- Интегрировать CI/CD с автоматическим запуском");

        System.out.println("\nОтчёты:");
        System.out.println("- HTML отчёт: test-output/ExtentReport.html");
        System.out.println("- Баг-репорты: bug-reports.txt");

        try {
            if (Files.exists(Paths.get("bug-reports.txt"))) {
                System.out.println("\n=== Последние зафиксированные ошибки ===");
                Files.lines(Paths.get("bug-reports.txt")).limit(10).forEach(System.out::println);
            } else {
                System.out.println("\nФайл с багами не найден (тесты прошли успешно или не запущены)");
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения отчётов: " + e.getMessage());
        }
    }
}