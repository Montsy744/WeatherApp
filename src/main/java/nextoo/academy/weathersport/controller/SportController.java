package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping({"/sports", "/sports/"})
public interface SportController {
    @GetMapping
    ResponseEntity<List<SportBasicResponse>> getAllSports();

    @GetMapping("/indoor")
    ResponseEntity<List<SportBasicResponse>> getByIndoorTrue();

    @GetMapping("/preference")
    ResponseEntity<List<SportResponse>>  getByPreference(
            @RequestParam final List<WeatherType> weathers,
            @RequestParam(required = false) final InOutdoorType in,
            @RequestParam(required = false) final InOutdoorType out
            );

    @GetMapping("/city")
    ResponseEntity<SportCityWeatherResponse> getByCityNameAndDate(
            @RequestParam final String city,
            @RequestParam final String date
    );

    @GetMapping("/city/hour")
    ResponseEntity<SportInfoHourResponse> getByCityNameAndHour(
            @RequestParam final String city,
            @RequestParam final String date,
            @RequestParam final String hour
    );

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<SportResponse> createSport(@RequestBody final SportRequest request);

    @DeleteMapping("/{name}")
    ResponseEntity<SportResponse> deleteSport(@PathVariable final String name);
}
