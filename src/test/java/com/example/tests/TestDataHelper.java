package com.example.tests;

/**
 * Helper class to share test data between tests
 */
public class TestDataHelper {
    private static String createdUsername;
    private static final String PASSWORD = "Test123";
    
    public static void setCreatedUsername(String username) {
        createdUsername = username;
    }
    
    public static String getCreatedUsername() {
        return createdUsername != null ? createdUsername : "Usertest";
    }
    
    public static String getPassword() {
        return PASSWORD;
    }
}

