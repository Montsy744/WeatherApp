package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.HumidityService;
import nextoo.academy.weathersport.controller.HumidityController;
import nextoo.academy.weathersport.dto.response.HumidityResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class HumidityControllerImpl implements HumidityController {

    private final HumidityService service;

    @Override
    public ResponseEntity<HumidityResponse> getHumidityInfo(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(service.getHumidityStat(cityName)));
    }

    @Override
    public ResponseEntity<HumidityResponse> getHumidityInfo() {
        return ResponseEntity.of(Optional.ofNullable(service.getHumidityStat()));
    }
}
