package org.example.weathersystem.WeatherServices;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Service
public class CountDate {

    public String countPrevDay(String date) {
        String result = processDate(date);
        try {
            LocalDate parsed = LocalDate.parse(result);
            return parsed.minusDays(1).toString();
        } catch (DateTimeParseException e) {
            return "";
        }
    }

    public String countNextDay(String date) {
        String result = processDate(date);
        try {
            LocalDate parsed = LocalDate.parse(result);
            return parsed.plusDays(1).toString();
        } catch (DateTimeParseException e) {
            return "";
        }
    }

    public String countWeek(String date) {
        String result = processDate(date);
        try {
            LocalDate parsed = LocalDate.parse(result);
            return parsed.plusDays(6).toString();
        } catch (DateTimeParseException e) {
            return "";
        }
    }

    public String countNextWeek(String date) {
        String result = processDate(date);
        try {
            LocalDate parsed = LocalDate.parse(result);
            return parsed.plusDays(1).toString();
        } catch (DateTimeParseException e) {
            return "";
        }
    }
    public String countPrevWeek(String date) {
        String result = processDate(date);
        try {
            LocalDate parsed = LocalDate.parse(result);
            return parsed.minusDays(7).toString();
        } catch (DateTimeParseException e) {
            return "";
        }
    }

    private String processDate(String date) {
        if (date == null || date.isEmpty()) {
            return "";
        }

        String dateCp = date;
        int tIndex = dateCp.indexOf("T");
        if (tIndex > 0) {
            dateCp = dateCp.substring(0, tIndex);
        }
        if (dateCp.length() > 10) {
            dateCp = dateCp.substring(0,10);
        }

        String[] parts = dateCp.split("-");
        if (parts.length < 3) {
            return "";
        }

        String year = parts[0];
        String month = parts[1];
        String day = parts[2];

        try {
            int m = Integer.parseInt(month);
            int d = Integer.parseInt(day);
            return String.format("%s-%02d-%02d", year, m, d);
        } catch (NumberFormatException e) {
            return "";
        }
    }
}
