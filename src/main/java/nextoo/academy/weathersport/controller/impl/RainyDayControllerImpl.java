package nextoo.academy.weathersport.controller.impl;

import nextoo.academy.weathersport.controller.RainyDayController;
import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RainyDayControllerImpl implements RainyDayController {
    @Override
    public ResponseEntity<CityWeatherResponse> getRainyDay(String cityName) {
        return null;
    }
}
