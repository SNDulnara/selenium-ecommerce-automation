package com.qaautomation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load configuration properties
    public static void loadProperties() {

        properties = new Properties();

        try (FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties")) {

            properties.load(file);

        } catch (IOException e) {

            throw new RuntimeException(
                "Unable to load config.properties file", e
            );
        }
    }

    // Get a configuration value using its key
    public static String getProperty(String key) {

        if (properties == null) {
            loadProperties();
        }

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                "Missing or empty configuration property: " + key
            );
        }

        return value.trim();
    }
}
