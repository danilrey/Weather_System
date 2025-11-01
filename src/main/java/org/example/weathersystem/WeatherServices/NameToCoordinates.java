package org.example.weathersystem.WeatherServices;

import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class NameToCoordinates {
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Double> getCoordinates(String location) {
        String geoUrl = "http://geocoding-api.open-meteo.com/v1/search?name=" + location;
        String geoResponse = restTemplate.getForObject(geoUrl, String.class);
        JSONObject geoJson = new JSONObject(geoResponse);

        if (!geoJson.has("results")) {
            return null;
        }

        JSONObject firstResult = geoJson
                .getJSONArray("results")
                .getJSONObject(0);

        List<Double> coordinates = new ArrayList<>();
        coordinates.add(firstResult.getDouble("latitude"));
        coordinates.add(firstResult.getDouble("longitude"));
        return coordinates;
    }
}
