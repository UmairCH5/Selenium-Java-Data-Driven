package com.example.framework.config;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class DataConfig {
    private static final String DATA_CONFIG_FILE = "config/data-config.yaml";
    private static DataConfig instance;

    @JsonProperty("defaultDataSource")
    private String defaultDataSource;

    @JsonProperty("dataSources")
    private Map<String, Map<String, Object>> dataSources = new HashMap<>();

    private DataConfig() {
    }

    public static synchronized DataConfig getInstance() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static DataConfig load() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        Path path = Path.of(DATA_CONFIG_FILE);
        try {
            return mapper.readValue(Files.newInputStream(path), DataConfig.class);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load data configuration from " + path.toAbsolutePath(), e);
        }
    }

    public String getDefaultDataSource() {
        return defaultDataSource;
    }

    public Map<String, Map<String, Object>> getDataSources() {
        return dataSources;
    }

    @JsonAnySetter
    public void addDataSource(String name, Map<String, Object> config) {
        dataSources.put(name, config);
    }
}
