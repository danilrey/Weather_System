package org.example.weathersystem.UrlBuilder;

import lombok.Getter;
import org.example.weathersystem.WeatherServices.CountDate;

@Getter
public class Url {
    private static final String baseUrl = "https://api.open-meteo.com/v1/forecast?";
    private final String url;
    static CountDate counter = new CountDate();

    private Url(String url) {
        this.url = url;
    }

    public static class UrlBuilder {
        private String url;

        public UrlBuilder(Double lat, Double lon) {
            this.url = baseUrl + "latitude=" + lat + "&longitude=" + lon;
        }

        public UrlBuilder current() {
            this.url = url + "&current_weather=true";
            return this;
        }

        public UrlBuilder forecast(int days) {
            this.url = url + "&forecast_days=" + days;
            return this;
        }

        public UrlBuilder past(int days) {
            this.url = url + "&past_days=" + days;
            return this;
        }

        public UrlBuilder hourly() {
            this.url = url + "&hourly=temperature_2m,relativehumidity_2m,windspeed_10m";
            return this;
        }

        public UrlBuilder daily() {
            this.url = url + "&daily=temperature_2m_mean,temperature_2m_max,temperature_2m_min,sunrise,sunset";
            return this;
        }
         public UrlBuilder date(String date) {
            this.url = url + "&start_date=" +  date + "&end_date=" + date;
            return this;
         }
         public UrlBuilder week(String date) {
            this.url = url + "&start_date=" +  date + "&end_date=" + counter.countWeek(date);
            return this;
         }

        public Url build() {
            url = url + "&timezone=auto";
            return new Url(url);
        }

    }
}
