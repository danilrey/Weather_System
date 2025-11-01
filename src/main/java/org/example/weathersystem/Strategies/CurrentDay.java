package org.example.weathersystem.Strategies;

import org.example.weathersystem.UrlBuilder.Director;
import org.example.weathersystem.UrlBuilder.Url;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class CurrentDay extends WeatherStrategy {

    @Override
    public JSONObject getWeather(String location) {
        Director director = getDirector(location);
        Url url = director.currentWeather();
        return getResponse(url);
    }
}
