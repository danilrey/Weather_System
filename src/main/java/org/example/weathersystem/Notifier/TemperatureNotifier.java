package org.example.weathersystem.Notifier;

import org.example.weathersystem.Strategies.CurrentDay;
import org.example.weathersystem.WeatherServices.WeatherService;
import org.springframework.stereotype.Service;

@Service
public class TemperatureNotifier implements Notifier {
    WeatherService weatherService =  new WeatherService();


    @Override
    public String sendNotification(String location) {
        weatherService.setStrategy(new CurrentDay());
        return weatherService.getTemperature(location);
    }
}
