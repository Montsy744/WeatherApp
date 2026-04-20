package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.RainyDaysService;
import nextoo.academy.weathersport.controller.RainyDayController;
import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class RainyDayControllerImpl implements RainyDayController {

    private final RainyDaysService service;

    @Override
    public ResponseEntity<CityWeatherResponse> getRainyDay(String cityName) {
        return ResponseEntity.of(Optional.ofNullable(service.getRainyDays(cityName)));
    }

    @Override
    public ResponseEntity<CityWeatherResponse> getRainyDay() {
        return ResponseEntity.of(Optional.ofNullable(service.getRainyDays()));
    }
}
