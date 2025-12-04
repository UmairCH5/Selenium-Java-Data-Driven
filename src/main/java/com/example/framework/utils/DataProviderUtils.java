package com.example.framework.utils;

import com.example.framework.config.DataConfig;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DataProviderUtils {

    @DataProvider(name = "csvUsers")
    public static Iterator<Object[]> csvUsers(ITestContext context) {
        String sourceName = context.getCurrentXmlTest().getParameter("dataSource");
        if (sourceName == null || sourceName.isBlank()) {
            sourceName = DataConfig.getInstance().getDefaultDataSource();
        }
        return loadCsvData(sourceName).iterator();
    }

    private static List<Object[]> loadCsvData(String sourceName) {
        Map<String, Map<String, Object>> allSources = DataConfig.getInstance().getDataSources();
        Map<String, Object> sourceConfig = allSources.get(sourceName);
        if (sourceConfig == null) {
            throw new IllegalArgumentException("Data source not found: " + sourceName);
        }
        String type = String.valueOf(sourceConfig.getOrDefault("type", "csv"));
        if (!"csv".equalsIgnoreCase(type)) {
            throw new UnsupportedOperationException("Only CSV data sources are implemented in this sample. Requested: " + type);
        }
        String file = String.valueOf(sourceConfig.get("file"));
        String delimiter = String.valueOf(sourceConfig.getOrDefault("delimiter", ","));
        Path path = Path.of(file);
        try (Reader reader = Files.newBufferedReader(path);
             CSVParser csvParser = CSVFormat.DEFAULT
                     .withFirstRecordAsHeader()
                     .withIgnoreEmptyLines()
                     .withTrim()
                     .withDelimiter(delimiter.charAt(0))
                     .parse(reader)) {
            List<Object[]> records = new ArrayList<>();
            for (CSVRecord record : csvParser) {
                records.add(new Object[]{record.toMap()});
            }
            return records;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read CSV file: " + path.toAbsolutePath(), e);
        }
    }
}
