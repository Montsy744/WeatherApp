package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.services.HotDayService;
import nextoo.academy.weathersport.controller.HotDayController;
import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class HotDayControllerImpl implements HotDayController {

    private final HotDayService hotDayService;

    @Override
    public ResponseEntity<DayInfoResponse> getByCityName(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay(cityName)));
    }

    @Override
    public ResponseEntity<DayInfoResponse> getDefault() {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay()));
    }
}
