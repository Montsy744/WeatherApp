package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.DailyWeatherToCityService;
import nextoo.academy.weathersport.controller.definition.WeatherByCity;
import nextoo.academy.weathersport.dto.response.CityWeatherDTOResp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WeatherByCityImpl implements WeatherByCity {

    private final DailyWeatherToCityService dailyWeatherToCityService;

    public ResponseEntity<CityWeatherDTOResp> getCityInfo(@PathVariable final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(dailyWeatherToCityService.getCityWeatherBO(cityName)));
    }
}
