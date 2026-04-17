package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.HotDayService;
import nextoo.academy.weathersport.controller.definition.HotDay;
import nextoo.academy.weathersport.dto.response.DayInfoDTOResp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class HotDayImpl implements HotDay{

    private final HotDayService hotDayService;

    @Override
    public ResponseEntity<DayInfoDTOResp> getMustHotDay(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay(cityName)));
    }
}
