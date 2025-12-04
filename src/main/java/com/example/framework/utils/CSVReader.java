package com.example.framework.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading CSV files
 */
public class CSVReader {
    
    /**
     * Reads CSV file and returns list of records as maps
     * @param csvPath Path to the CSV file
     * @return List of CSV records as maps (column name -> value)
     */
    public static List<CSVRecord> readCSV(String csvPath) {
        Path path = Path.of(csvPath);
        try (Reader reader = Files.newBufferedReader(path);
             CSVParser csvParser = CSVFormat.DEFAULT
                     .withFirstRecordAsHeader()
                     .withIgnoreEmptyLines()
                     .withTrim()
                     .parse(reader)) {
            
            List<CSVRecord> records = new ArrayList<>();
            for (CSVRecord record : csvParser) {
                records.add(record);
            }
            return records;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read CSV file: " + path.toAbsolutePath(), e);
        }
    }
    
    /**
     * Gets the first record from CSV file
     * @param csvPath Path to the CSV file
     * @return First CSV record as a map
     */
    public static CSVRecord getFirstRecord(String csvPath) {
        List<CSVRecord> records = readCSV(csvPath);
        if (records.isEmpty()) {
            throw new IllegalStateException("CSV file is empty: " + csvPath);
        }
        return records.get(0);
    }
}

