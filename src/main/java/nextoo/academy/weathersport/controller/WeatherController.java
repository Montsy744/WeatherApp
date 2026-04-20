package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/city")
public interface WeatherController {
    @GetMapping("/{cityName}")
    ResponseEntity<CityWeatherResponse> getWeather(@PathVariable final String cityName);
    @GetMapping("")
    ResponseEntity<CityWeatherResponse> getWeather();
}
