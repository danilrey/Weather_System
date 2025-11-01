package org.example.weathersystem;

import org.example.weathersystem.Notifier.*;
import org.example.weathersystem.Strategies.CurrentDay;
import org.example.weathersystem.Strategies.CurrentWeek;
import org.example.weathersystem.Strategies.DateDay;
import org.example.weathersystem.Strategies.DateWeek;
import org.example.weathersystem.WeatherServices.CountDate;
import org.example.weathersystem.WeatherServices.WeatherService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WeatherController {
    private final WeatherService weatherService;
    private final CountDate counter;
    private final Publisher publisher;

    public WeatherController(WeatherService weatherService,
                             CountDate counter,
                             Publisher publisher) {
        this.weatherService = weatherService;
        this.counter = counter;
        this.publisher = publisher;
    }

    @GetMapping("/")
    public String index(Model model) {
        weatherService.setStrategy(new CurrentDay());
        return "index";
    }

    @GetMapping("/weather-today")
    public String getWeather(@RequestParam String location, Model model) {
        weatherService.setStrategy(new CurrentDay());
        String temp = weatherService.getTemperature(location);
        String windSpeed = weatherService.getWindSpeed(location);
        String currentDay = weatherService.getCurrentDate(location);
        String prevDay = counter.countPrevDay(currentDay);
        String nextDay = counter.countNextDay(currentDay);
        List<String> hour = weatherService.getHour(location);
        List<String> tempHour = weatherService.getTempHour(location);
        List<String> humidityHour = weatherService.getHumidityHour(location);
        List<String> windSpeedHour = weatherService.getWindSpeedHour(location);

        model.addAttribute("prevDay", prevDay);
        model.addAttribute("nextDay", nextDay);
        model.addAttribute("location", location);
        model.addAttribute("currentDate", currentDay);
        model.addAttribute("temp", temp);
        model.addAttribute("windSpeed", windSpeed);
        model.addAttribute("hour", hour);
        model.addAttribute("tempHour", tempHour);
        model.addAttribute("windSpeedHour", windSpeedHour);
        model.addAttribute("humidityHour", humidityHour);
        return "weather-today";
    }

    @GetMapping("/current-week")
    public String getCurrentWeatherWeek(@RequestParam String location,
                                 Model model) {
        weatherService.setStrategy(new CurrentWeek());
        List<String> days = weatherService.getDays(location);
        List<String> tempMean = weatherService.getTempMean(location);
        List<String> tempMax = weatherService.getTempMax(location);
        List<String> tempMin = weatherService.getTempMin(location);
        List<String> sunrise = weatherService.getSunrise(location);
        List<String> sunset = weatherService.getSunset(location);
        String nextWeek = counter.countNextWeek(days.getLast());
        String prevWeek = counter.countPrevWeek(days.getFirst());

        model.addAttribute("nextWeek", nextWeek);
        model.addAttribute("prevWeek", prevWeek);
        model.addAttribute("location", location);
        model.addAttribute("days", days);
        model.addAttribute("tempMean", tempMean);
        model.addAttribute("tempMax", tempMax);
        model.addAttribute("tempMin", tempMin);
        model.addAttribute("sunrise", sunrise);
        model.addAttribute("sunset", sunset);
        return "current-week";
    }

    @GetMapping("/date-week")
    public String getDateWeatherWeek(@RequestParam String location,
                                     @RequestParam String date,
                                        Model model) {
        weatherService.setStrategy(new DateWeek(date));
        List<String> days = weatherService.getDays(location);
        List<String> tempMean = weatherService.getTempMean(location);
        List<String> tempMax = weatherService.getTempMax(location);
        List<String> tempMin = weatherService.getTempMin(location);
        List<String> sunrise = weatherService.getSunrise(location);
        List<String> sunset = weatherService.getSunset(location);
        String nextWeek = counter.countNextWeek(days.getLast());
        String prevWeek = counter.countPrevWeek(days.getFirst());

        model.addAttribute("nextWeek", nextWeek);
        model.addAttribute("prevWeek", prevWeek);
        model.addAttribute("location", location);
        model.addAttribute("days", days);
        model.addAttribute("tempMean", tempMean);
        model.addAttribute("tempMax", tempMax);
        model.addAttribute("tempMin", tempMin);
        model.addAttribute("sunrise", sunrise);
        model.addAttribute("sunset", sunset);
        return "date-week";
    }

    @GetMapping("/weather-day")
    public String getWeatherDay(@RequestParam String date,
                                @RequestParam String location,
                                Model model) {
        weatherService.setStrategy(new DateDay(date));
        List<String> hour = weatherService.getHour(location);
        List<String> tempHour = weatherService.getTempHour(location);
        List<String> humidityHour = weatherService.getHumidityHour(location);
        List<String> windSpeedHour = weatherService.getWindSpeedHour(location);
        String prevDay = counter.countPrevDay(date);
        String nextDay = counter.countNextDay(date);

        model.addAttribute("prevDay", prevDay);
        model.addAttribute("nextDay", nextDay);
        model.addAttribute("location", location);
        model.addAttribute("date", date);
        model.addAttribute("hour", hour);
        model.addAttribute("tempHour", tempHour);
        model.addAttribute("windSpeedHour", windSpeedHour);
        model.addAttribute("humidityHour", humidityHour);

        return "weather-day";
    }

    @PostMapping("/sendNotification")
    @ResponseBody
    public String sendNotification() {
        return publisher.getNotifications("Astana");
    }

    @PostMapping(value = "/check", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public String checkSwitch(@RequestBody SwitchPayload payload) {
        if (payload == null || payload.getId() == null) return "bad payload";
        switch (payload.getId()) {
            case "switchTemperature":
                Notifier temp = new TemperatureNotifier();
                if (payload.isValue()) {
                    publisher.add(temp);
                } else {
                    publisher.remove(TemperatureNotifier.class);
                }
            break;

            case "switchIsDay":
                Notifier isDay = new IsDayNotifier();
                if (payload.isValue()) {
                    publisher.add(isDay);
                } else {
                    publisher.remove(IsDayNotifier.class);
                }
            break;

            case "switchWindSpeed":
                Notifier windSpeed = new WindSpeedNotifier();
                if (payload.isValue()) {
                    publisher.add(new WindSpeedNotifier());
                } else  {
                    publisher.remove(WindSpeedNotifier.class);
                }
            break;
            default:
                break;
        }
        return "success";
    }


}
