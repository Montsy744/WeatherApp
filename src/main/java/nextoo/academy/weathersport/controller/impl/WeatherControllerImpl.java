package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.WeatherService;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.controller.WeatherController;
import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WeatherControllerImpl implements WeatherController {

    private final WeatherService service;
    private final Data data;


    public ResponseEntity<CityWeatherResponse> getWeather(@PathVariable final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(service.getWeatherResponse(cityName)));
    }

    public ResponseEntity<CityWeatherResponse> getWeather() {
        return null;
    }
}
