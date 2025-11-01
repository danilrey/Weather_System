package org.example.weathersystem.Strategies;

import org.example.weathersystem.UrlBuilder.Director;
import org.example.weathersystem.UrlBuilder.Url;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class DateDay extends WeatherStrategy {
    String date;

    public DateDay() {}
    public DateDay(String date) {
        this.date = date;
    }

    @Override
    public JSONObject getWeather(String location) {
        Director director = getDirector(location);
        Url url = director.hourlyDate(date);
        return getResponse(url);
    }
}
