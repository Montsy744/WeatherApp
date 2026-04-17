package nextoo.academy.weathersport.controller.definition;

import nextoo.academy.weathersport.dto.response.DayInfoDTOResp;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/hotDay")
public interface HotDay {
    @GetMapping("/{cityName}")
    ResponseEntity<DayInfoDTOResp> getMustHotDay(@PathVariable final String cityName);
}
