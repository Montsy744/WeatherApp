package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/hotDay")
public interface HotDayController {
    @GetMapping("/{cityName}")
    ResponseEntity<DayInfoResponse> getMustHotDay(@PathVariable final String cityName);
    @GetMapping("")
    ResponseEntity<DayInfoResponse> getMustHotDay();
}
