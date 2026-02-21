package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String configPath = "src/test/resources/config.properties";

    // Static block ensures file loads once
    static {
        try {
            properties = new Properties();
            FileInputStream file = new FileInputStream(configPath);
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file", e);
        }
    }

    // Public method to fetch values
    public static String get(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException("Key not found in config.properties: " + key);
        }

        return value.trim();
    }

    // Optional helper for boolean values
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
