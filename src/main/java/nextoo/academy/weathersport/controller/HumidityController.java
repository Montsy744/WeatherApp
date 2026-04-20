package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.HumidityResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/humidity")
public interface HumidityController {
    @GetMapping("/{cityName}")
    ResponseEntity<HumidityResponse> getHumidityInfo(@PathVariable final String cityName);
    @GetMapping("")
    ResponseEntity<HumidityResponse> getHumidityInfo();
}
