package edu.farmingdale.csc311_m04_assignment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

/**
 * # Weather Data Analyzer
 *
 * This interface serves as the main entry point and processing engine.
 *<p>
 * Features
 * - Parse CSV weather data
 * - Compute statistics using streams
 * - Categorize temperature using enhanced switch
 *</p>
 * <p>
 * Example
 * WeatherAnalyzer.main(new String[]{"data/weather.csv"});
 * </p>
 */
public interface WeatherAnalyzer {

    /**
     * Represents a single weather entry.
     *
     * @param date          Date of record
     * @param temperature   Temperature in °C
     * @param humidity      Humidity %
     * @param precipitation Precipitation in mm
     */
    record WeatherRecord(LocalDate date, double temperature, double humidity, double precipitation) {
    }

    /**
     * Parses CSV file into WeatherRecord list.
     * <p>
     * ## CSV Format
     * ```
     * date,temp,humidity,precipitation
     * 2025-01-01,25,60,0
     * ```
     */
    static List<WeatherRecord> parseCSV(String csvFile) throws IOException {
        return Files.lines(Path.of(csvFile))
                .skip(1)
                .map(line -> line.split(","))
                .map(parts -> new WeatherRecord(
                        LocalDate.parse(parts[0]),
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2]),
                        Double.parseDouble(parts[3])
                ))
                .toList();
    }


    /**
     * Calculates average temperature for a given month.
     *
     * @param specificMonth Month (1–12)
     * @return average temperature
     */
    static double averageTemperature(List<WeatherRecord> records, int specificMonth) {
        return records.stream()
                .filter(record -> record.date().getMonthValue() == specificMonth)
                .mapToDouble(WeatherRecord::temperature)
                .average()
                .orElse(0.0);
    }

    /**
     * Returns all days above a temperature threshold.
     */
    static List<WeatherRecord> getDaysAboveTemperature(List<WeatherRecord> records, double threshold) {
        return filter(records, record -> record.temperature() > threshold);
    }

    /**
     * Generic filter using functional programming.
     */
    static List<WeatherRecord> filter(List<WeatherRecord> records, Predicate<WeatherRecord> condition) {
        return records.stream().filter(condition).toList();
    }

    /**
     * Counts rainy days (precipitation > 0).
     */
    static long getRainyDayCount(List<WeatherRecord> records) {
        return records.stream()
                .filter(record -> record.precipitation() > 0)
                .count();
    }

    /**
     * Categorizes temperature using enhanced switch.
     */
    static String categorizeTemperature(double temperature) {
        return switch ((int) temperature / 10) {
            case 3, 4 -> "Hot";
            case 2 -> "Warm";
            default -> "Cold";
        };
    }


}
