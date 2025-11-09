package com.apiframework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads configuration from config.properties file
 * This class helps us manage all configurations in one place
 */
public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";

    // Static block loads properties when class is first used
    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file");
        }
    }

    /**
     * Get property value by key
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get Base URL
     */
    public static String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    /**
     * Get specific endpoint
     */
    public static String getEndpoint(String endpointKey) {
        return properties.getProperty("endpoint." + endpointKey);
    }
}

