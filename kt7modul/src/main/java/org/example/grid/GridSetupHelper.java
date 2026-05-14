package org.example.grid;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class GridSetupHelper {

    public static boolean isHubRunning() {
        try {
            URL url = new URL("http://localhost:4444/status");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            int responseCode = connection.getResponseCode();
            return responseCode == 200;
        } catch (IOException e) {
            return false;
        }
    }

    public static void waitForHub(int timeoutSeconds) {
        System.out.println("Ожидание запуска Selenium Grid Hub...");
        long startTime = System.currentTimeMillis();
        while (!isHubRunning() &&
                (System.currentTimeMillis() - startTime) < timeoutSeconds * 1000) {
            try {
                Thread.sleep(1000);
                System.out.print(".");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println();

        if (isHubRunning()) {
            System.out.println("✓ Selenium Grid Hub доступен на http://localhost:4444");
        } else {
            System.err.println("✗ Внимание: Selenium Grid Hub не обнаружен!");
            System.err.println("Пожалуйста, запустите Grid вручную:");
            System.err.println("1. Скачайте selenium-server-4.15.0.jar");
            System.err.println("2. Запустите hub: java -jar selenium-server-4.15.0.jar hub");
            System.err.println("3. Запустите node: java -jar selenium-server-4.15.0.jar node --detect-drivers");
        }
    }

    public static void printGridStatus() {
        System.out.println("\n=== Selenium Grid Status ===");
        if (isHubRunning()) {
            System.out.println("✓ Hub: RUNNING");
        } else {
            System.out.println("✗ Hub: NOT RUNNING");
        }
        System.out.println("===========================\n");
    }
}