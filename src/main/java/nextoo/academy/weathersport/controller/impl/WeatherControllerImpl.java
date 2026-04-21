package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.service.api.weather.HotDayService;
import nextoo.academy.weathersport.service.api.weather.HumidityService;
import nextoo.academy.weathersport.service.api.weather.RainyDaysService;
import nextoo.academy.weathersport.service.api.weather.WeatherService;
import nextoo.academy.weathersport.controller.WeatherController;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherSportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WeatherControllerImpl implements WeatherController {

    private final WeatherService weatherService;
    private final RainyDaysService rainyDaysService;
    private final HumidityService humidityService;
    private final HotDayService hotDayService;

    public ResponseEntity<CityWeatherSportResponse> getByCityName(@PathVariable final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(weatherService.getWeatherResponse(cityName)));
    }

    public ResponseEntity<CityWeatherSportResponse> getDefault() {
        return ResponseEntity.of(Optional.ofNullable(weatherService.getWeatherResponse()));
    }

    @Override
    public ResponseEntity<CityWeatherSportResponse> getByCityNameRainy(String cityName) {
        return ResponseEntity.of(Optional.ofNullable(rainyDaysService.getRainyDays(cityName)));
    }

    @Override
    public ResponseEntity<CityWeatherSportResponse> getDefaultRainy() {
        return ResponseEntity.of(Optional.ofNullable(rainyDaysService.getRainyDays()));
    }

    @Override
    public ResponseEntity<HumidityResponse> getByCityNameHumidity(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(humidityService.getHumidityStat(cityName)));
    }

    @Override
    public ResponseEntity<HumidityResponse> getDefaultHumidity() {
        return ResponseEntity.of(Optional.ofNullable(humidityService.getHumidityStat()));
    }

    @Override
    public ResponseEntity<DayInfoResponse> getByCityNameHotDay(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay(cityName)));
    }

    @Override
    public ResponseEntity<DayInfoResponse> getDefaultHotDay() {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay()));
    }
}
