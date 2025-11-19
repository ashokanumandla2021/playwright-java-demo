package com.example.playwright.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.IOException;
import java.io.InputStream;

public class ConfigManager {
    private static ConfigManager instance;
    private Configuration configuration;

    private ConfigManager() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.yaml")) {
            configuration = mapper.readValue(inputStream, Configuration.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.yaml", e);
        }
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public Configuration getConfig() {
        return configuration;
    }
}
