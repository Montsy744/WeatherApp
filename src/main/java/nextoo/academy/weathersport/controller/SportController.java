package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/sports")
public interface SportController {
    @GetMapping
    ResponseEntity<List<SportBasicResponse>> getAllSports();

    @GetMapping("/indoor")
    ResponseEntity<List<SportBasicResponse>> getByIndoorTrue();

    @GetMapping("/preference/{weather}")
    ResponseEntity<List<SportResponse>> getByPreference(@PathVariable final String weather);
    @GetMapping("/preference/{weathers}/{where}")
    ResponseEntity<List<SportResponse>>  getByPreference(@PathVariable final String weathers, @PathVariable final String where);

    @GetMapping("/city/{cityName}/{date}")
    ResponseEntity<SportCityWeatherResponse> getByCityNameDate(@PathVariable final String cityName, @PathVariable final String day);

    @GetMapping("/city/{cityName}/{date}/{hour}")
    ResponseEntity<SportInfoHourResponse> getByCityNameHour(@PathVariable final String cityName, @PathVariable final String day, @PathVariable final String hour);

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<SportResponse> createSport(@RequestBody final SportRequest request);

    @DeleteMapping("/{name}")
    ResponseEntity<SportResponse> deleteSport(@PathVariable final String name);
}
