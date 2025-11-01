package org.example.weathersystem.Strategies;

import org.example.weathersystem.UrlBuilder.Director;
import org.example.weathersystem.UrlBuilder.Url;
import org.example.weathersystem.WeatherServices.NameToCoordinates;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

public abstract class WeatherStrategy {
    private final RestTemplate restTemplate =  new RestTemplate();
    public final NameToCoordinates nameToCoordinates = new NameToCoordinates();

    protected Director getDirector(String location) {
        List<Double> coordinates = nameToCoordinates.getCoordinates(location);
        if (coordinates == null) {
            return null;
        }

        Url.UrlBuilder builder = new Url.UrlBuilder(coordinates.get(0),coordinates.get(1));
        return new Director(builder);
    }

    protected JSONObject getResponse(Url url) {
        ResponseEntity<String> response = restTemplate.getForEntity(url.getUrl(), String.class);
        return new JSONObject(response.getBody());
    }

    public abstract JSONObject getWeather(String location);
}
