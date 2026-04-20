package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.response.CityWeatherSportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/rainyDay")
public interface RainyDayController {
    @GetMapping("/{cityName}")
    ResponseEntity<CityWeatherSportResponse> getByCityName(@PathVariable String cityName);
    @GetMapping
    ResponseEntity<CityWeatherSportResponse> getDefault();
}
