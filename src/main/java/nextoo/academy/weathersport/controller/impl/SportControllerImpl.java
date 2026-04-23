package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.SportController;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.service.database.impl.SportCityServiceImpl;
import nextoo.academy.weathersport.service.database.impl.SportServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class SportControllerImpl implements SportController {

    private final SportServiceImpl service;
    private final SportCityServiceImpl cityService;

    @Override
    public ResponseEntity<List<SportBasicResponse>> getAllSports() {
        return ResponseEntity.of(Optional.ofNullable(service.getAllSports()));
    }

    @Override
    public ResponseEntity<List<SportBasicResponse>> getByIndoorTrue() {
        return ResponseEntity.of(Optional.ofNullable(service.findByIndoorTrue()));
    }

    @Override
    public ResponseEntity<List<SportResponse>> getByPreference(final String weather) {
        return ResponseEntity.of(Optional.ofNullable(service.getByPreference(weather)));
    }

    @Override
    public ResponseEntity<List<SportResponse>> getByPreference(final String weathers, final String where) {
        return ResponseEntity.of(Optional.ofNullable(service.getByPreferenceInOut(weathers, where)));
    }

    @Override
    public ResponseEntity<SportCityWeatherResponse> getByCityNameDate(final String cityName, final String date) {
        return ResponseEntity.of(Optional.ofNullable(cityService.getByCityNameDate(cityName, date)));
    }

    @Override
    public ResponseEntity<SportInfoHourResponse> getByCityNameHour(final String cityName, final String date, final String hour) {
        return ResponseEntity.of(Optional.ofNullable(cityService.getByCityNameHour(cityName,date, hour)));
    }

    @Override
    public ResponseEntity<SportResponse> createSport(final SportRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.createSport(request)));
    }

    @Override
    public ResponseEntity<SportResponse> deleteSport(final String name) {
        return ResponseEntity.of(Optional.ofNullable(service.deleteSport(name)));
    }
}
