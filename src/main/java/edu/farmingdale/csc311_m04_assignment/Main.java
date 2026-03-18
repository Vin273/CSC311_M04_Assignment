package edu.farmingdale.csc311_m04_assignment;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        String filePath = "src/main/resources/weatherdata.csv";
        var records = WeatherAnalyzer.parseCSV(filePath);

        double avgTemp = WeatherAnalyzer.averageTemperature(records, 8);
        var hotDays = WeatherAnalyzer.getDaysAboveTemperature(records, 30);
        long rainyDays = WeatherAnalyzer.getRainyDayCount(records);

        String weatherReport = """
                        WEATHER REPORT
                    Average Temp (): %.2f°C
                    Days Above 30°C: %d
                    Rainy Days: %d
                """.formatted(avgTemp, hotDays.size(), rainyDays);

        System.out.println(weatherReport);

        hotDays.forEach(r ->
                System.out.println(r.date() + ": " + WeatherAnalyzer.categorizeTemperature(r.temperature()))
        );
    }
}
