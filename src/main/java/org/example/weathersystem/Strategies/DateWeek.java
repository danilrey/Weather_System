package org.example.weathersystem.Strategies;

import org.example.weathersystem.UrlBuilder.Director;
import org.example.weathersystem.UrlBuilder.Url;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class DateWeek extends WeatherStrategy{
    String date;
    public DateWeek(){}
    public DateWeek(String date) {
        this.date = date;
    }

    @Override
    public JSONObject getWeather(String location) {
        Director director = getDirector(location);
        Url url = director.forWeek(date);
        return getResponse(url);
    }
}
