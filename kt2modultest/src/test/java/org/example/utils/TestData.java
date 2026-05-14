package org.example.utils;

import java.util.UUID;

public class TestData {

    public static String generateUniqueEmail() {
        return "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    public static String generateUniquePhone() {
        return "9" + (int)(Math.random() * 900000000 + 100000000);
    }

    public static String getValidPassword() {
        return "TestPass123!";
    }

    public static String getInvalidEmail() {
        return "invalid-email";
    }

    public static String getShortPassword() {
        return "123";
    }
}