package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherSportResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/city")
public interface WeatherController {
    @GetMapping("/{cityName}")
    ResponseEntity<CityWeatherSportResponse> getByCityName(@PathVariable final String cityName);
    @GetMapping
    ResponseEntity<CityWeatherSportResponse> getDefault();

    @GetMapping("/{cityName}/rainyDay")
    ResponseEntity<CityWeatherSportResponse> getByCityNameRainy(@PathVariable String cityName);
    @GetMapping("/rainyDay")
    ResponseEntity<CityWeatherSportResponse> getDefaultRainy();

    @GetMapping("/{cityName}/humidity")
    ResponseEntity<HumidityResponse> getByCityNameHumidity(@PathVariable final String cityName);
    @GetMapping("/humidity")
    ResponseEntity<HumidityResponse> getDefaultHumidity();

    @GetMapping("/{cityName}/hotDay")
    ResponseEntity<DayInfoResponse> getByCityNameHotDay(@PathVariable final String cityName);
    @GetMapping("/hotDay")
    ResponseEntity<DayInfoResponse> getDefaultHotDay();
}
