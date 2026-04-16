package nextoo.academy.weathersport.controller.definition;

import nextoo.academy.weathersport.controller.dto.response.CityInfoRespDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/city")
public interface WeatherByCity {
    @GetMapping("/{cityName}")
    ResponseEntity<CityInfoRespDTO> getCityInfo(@PathVariable String cityName);
}
