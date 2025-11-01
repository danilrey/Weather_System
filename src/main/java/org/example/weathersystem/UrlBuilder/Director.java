package org.example.weathersystem.UrlBuilder;

public class Director {
    private final Url.UrlBuilder builder;

    public Director(Url.UrlBuilder builder) {
        this.builder = builder;
    }

    public Url currentWeather() {
        return builder.current().hourly().forecast(1).build();
    }

    public Url forWeek(String date) {
        return builder.daily().week(date).build();
    }
    public Url forWeek() {
        return builder.current().daily().forecast(4).past(3).build();
    }

    public Url forecastDaily(int days) {
        return builder.daily().forecast(days).build();
    }

    public Url pastDaily(int days) {
        return builder.daily().past(days).forecast(1).build();
    }

    public Url hourlyDate(String date) {
        return builder.hourly().date(date).build();
    }
}
