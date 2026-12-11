package com.automationexercise.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = new Properties();
    private static final Logger LOGGER = LogManager.getLogger(ConfigReader.class);
    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Config file not found: " + CONFIG_FILE);
            }
            PROPERTIES.load(input);
            LOGGER.info("Configuration loaded from {}", CONFIG_FILE);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read config file: " + CONFIG_FILE, e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value.trim();
    }
}
