package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.services.WeatherService;
import nextoo.academy.weathersport.controller.WeatherController;
import nextoo.academy.weathersport.dto.response.CityWeatherSportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WeatherControllerImpl implements WeatherController {

    private final WeatherService service;

    public ResponseEntity<CityWeatherSportResponse> getByCityName(@PathVariable final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(service.getWeatherResponse(cityName)));
    }

    public ResponseEntity<CityWeatherSportResponse> getDefault() {
        return ResponseEntity.of(Optional.ofNullable(service.getWeatherResponse()));
    }
}
