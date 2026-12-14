package com.orangehrm.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();
    private ConfigReader() {}

    public static void loadProperties() {

        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if(input == null) throw new IllegalStateException("config.properties not found");
            properties.load(input);
            log.info("config.properties loaded successfully");

        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    public static String get(String key) {
        if(properties.isEmpty()) loadProperties();
        String value = properties.getProperty(key);
        if(value == null || value.isBlank()) {
            log.error("Missing configuration property: {}", key);
            throw new IllegalArgumentException("Missing configuration property: " + key);
        }
        //Do not log credential values
        log.debug("Configuration property '{}' retrieved", key);
        return value.trim();
    }

    public static String getProperty(String key) {
        return get(key);
    }
}
