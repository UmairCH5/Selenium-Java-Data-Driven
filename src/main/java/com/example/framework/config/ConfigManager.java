package com.example.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Properties;

public final class ConfigManager {
    private static final String CONFIG_FILE = "config/framework.properties";
    private static Properties properties;

    private ConfigManager() {
    }

    public static synchronized void load() {
        if (properties != null) {
            return;
        }
        properties = new Properties();
        Path path = Path.of(CONFIG_FILE);
        try (InputStream inputStream = Files.newInputStream(path)) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load framework properties from " + path.toAbsolutePath(), e);
        }
    }

    private static String get(String key) {
        if (properties == null) {
            load();
        }
        String value = properties.getProperty(key);
        if (Objects.isNull(value)) {
            throw new IllegalArgumentException("Configuration key not found: " + key);
        }
        return value.trim();
    }

    public static String getBaseUrl() {
        return get("baseUrl");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static long getTimeoutSeconds() {
        return Long.parseLong(get("timeoutSeconds"));
    }

    public static long getImplicitWaitSeconds() {
        return Long.parseLong(get("implicitWaitSeconds"));
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(get("screenshotOnFailure"));
    }
}
