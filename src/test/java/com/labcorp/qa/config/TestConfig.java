package com.labcorp.qa.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {
    private static final Properties JOB_DATA = loadProperties("testdata/labcorp-job.properties");

    private TestConfig() {
    }

    public static String get(String key) {
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override;
        }
        String value = JOB_DATA.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing test configuration value: " + key);
        }
        return value;
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    private static Properties loadProperties(String classpathResource) {
        Properties properties = new Properties();
        try (InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(classpathResource)) {
            if (stream == null) {
                throw new IllegalStateException("Resource not found: " + classpathResource);
            }
            properties.load(stream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load " + classpathResource, exception);
        }
        return properties;
    }
}
