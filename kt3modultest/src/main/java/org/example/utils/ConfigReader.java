package org.example.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        // Пробуем загрузить из classpath
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
                System.out.println("Config file loaded successfully");
            } else {
                System.err.println("config.properties not found in classpath");
                // Создаем дефолтные значения
                properties.setProperty("url", "https://www.saucedemo.com/");
                properties.setProperty("username", "standard_user");
                properties.setProperty("password", "secret_sauce");
                properties.setProperty("browser", "chrome");
                System.out.println("Using default configuration");
            }
        } catch (IOException e) {
            System.err.println("Error loading config.properties: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.err.println("Property '" + key + "' not found in config");
        }
        return value;
    }

    public static String getUrl() {
        return getProperty("url");
    }

    public static String getUsername() {
        return getProperty("username");
    }

    public static String getPassword() {
        return getProperty("password");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }
}