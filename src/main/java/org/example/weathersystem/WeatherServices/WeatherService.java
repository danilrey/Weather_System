package org.example.weathersystem.WeatherServices;

import lombok.Setter;
import org.example.weathersystem.Strategies.WeatherStrategy;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class WeatherService {

    @Setter
    WeatherStrategy strategy;
    JSONObject json;



    public String getTemperature(String location) {
        json = strategy.getWeather(location);
        String temp = json.getJSONObject("current_weather").get("temperature").toString();
        if (temp == null || temp.equals("null")) {
            return "Sorry can't find location";
        } else {
            return temp + " ℃";
        }
    }

    public String getWindSpeed(String location) {
        json = strategy.getWeather(location);
        String windSpeed = json.getJSONObject("current_weather").get("windspeed").toString();
        if (windSpeed == null || windSpeed.equals("null")) {
            return "Sorry can't find location";
        } else  {
            return windSpeed + " km/h";
        }
    }

    public String getCurrentDate(String location) {
        json = strategy.getWeather(location);
        String currentDay = json.getJSONObject("current_weather").get("time").toString();
        if (currentDay == null || currentDay.equals("null")) {
            return "Sorry can't find location";
        } else {
            return currentDay;
        }
    }

    public List<String> getHour(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("hourly").getJSONArray("time"));
    }

    public List<String> getTempHour(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("hourly").getJSONArray("temperature_2m"));
    }

    public List<String> getHumidityHour(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("hourly").getJSONArray("relativehumidity_2m"));
    }

    public List<String> getWindSpeedHour(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("hourly").getJSONArray("windspeed_10m"));
    }

    private List<String> toList(JSONArray jsonArray) {
        if (jsonArray == null) return List.of();
        List<String> list = new ArrayList<>(jsonArray.length());
        for (int i = 0; i < jsonArray.length(); i++) {
            Object v = jsonArray.opt(i);
            list.add(v == null || v == JSONObject.NULL ? null : v.toString());
        }
        return list;
    }

    public List<String> getDays(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("time"));
    }

    public List<String> getTempMean(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("temperature_2m_mean"));
    }

    public List<String> getTempMax(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("temperature_2m_max"));
    }

    public List<String> getTempMin(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("temperature_2m_min"));
    }

    public List<String> getSunrise(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("sunrise"));
    }

    public List<String> getSunset(String location) {
        json = strategy.getWeather(location);
        return toList(json.getJSONObject("daily").getJSONArray("sunset"));
    }

    public String getIsDay(String location) {
        json = strategy.getWeather(location);
        String currentIsDay = json.getJSONObject("current_weather").get("is_day").toString();
        if (currentIsDay == null || currentIsDay.equals("null")) {
            return "Sorry can't find location";
        } else {
            if (currentIsDay.equals("0")) {
                return " is dark";
            } else {
                return "is light";
            }
        }
    }
}
