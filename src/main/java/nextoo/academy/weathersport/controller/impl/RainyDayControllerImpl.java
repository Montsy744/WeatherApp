package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.services.RainyDaysService;
import nextoo.academy.weathersport.controller.RainyDayController;
import nextoo.academy.weathersport.dto.response.CityWeatherSportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class RainyDayControllerImpl implements RainyDayController {

    private final RainyDaysService service;

    @Override
    public ResponseEntity<CityWeatherSportResponse> getByCityName(String cityName) {
        return ResponseEntity.of(Optional.ofNullable(service.getRainyDays(cityName)));
    }

    @Override
    public ResponseEntity<CityWeatherSportResponse> getDefault() {
        return ResponseEntity.of(Optional.ofNullable(service.getRainyDays()));
    }
}
