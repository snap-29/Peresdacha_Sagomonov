package org.example.config;

import java.io.InputStream;
import java.util.Properties;

public class GridConfig {
    private static Properties properties = new Properties();

    static {
        try (InputStream input = GridConfig.class.getClassLoader()
                .getResourceAsStream("grid-config.properties")) {
            if (input == null) {
                setDefaultProperties();
            } else {
                properties.load(input);
            }
        } catch (Exception e) {
            setDefaultProperties();
        }
    }

    private static void setDefaultProperties() {
        properties.setProperty("grid.hub.url", "http://localhost:4444");
        properties.setProperty("grid.max.sessions", "5");
        properties.setProperty("test.timeout.seconds", "30");
        properties.setProperty("test.parallel.threads", "3");
    }

    public static String getHubUrl() {
        return properties.getProperty("grid.hub.url");
    }

    public static int getMaxSessions() {
        return Integer.parseInt(properties.getProperty("grid.max.sessions"));
    }

    public static int getTestTimeout() {
        return Integer.parseInt(properties.getProperty("test.timeout.seconds"));
    }

    public static int getParallelThreads() {
        return Integer.parseInt(properties.getProperty("test.parallel.threads"));
    }
}