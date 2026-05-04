package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.SportController;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.service.database.SportService;
import nextoo.academy.weathersport.service.database.impl.SportServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class SportControllerImpl implements SportController {

    private final SportService service;

    @Override
    public ResponseEntity<List<SportBasicResponse>> getAllSports() {
        return ResponseEntity.of(Optional.ofNullable(service.getAllSports()));
    }

    @Override
    public ResponseEntity<List<SportBasicResponse>> getByIndoorTrue() {
        return ResponseEntity.of(Optional.ofNullable(service.findByIndoorTrue()));
    }

    @Override
    public ResponseEntity<List<SportResponse>> getByPreference(final List<WeatherType> weathers, final InOutdoorType in, final InOutdoorType out) {
        return (ObjectUtils.isEmpty(in) && ObjectUtils.isEmpty(out))
                ? ResponseEntity.of(Optional.ofNullable(service.getByPreference(weathers)))
                : ResponseEntity.of(Optional.ofNullable(service.getByPreferenceInOut(weathers, in, out)));
    }

    @Override
    public ResponseEntity<SportCityWeatherResponse> getByCityNameAndDate(final String city, final String date) {
        return ResponseEntity.of(Optional.ofNullable(service.getByCityNameDate(city, date)));
    }

    @Override
    public ResponseEntity<SportInfoHourResponse> getByCityNameAndHour(final String city, final String date, final String hour) {
        return ResponseEntity.of(Optional.ofNullable(service.getByCityNameHour(city,date, hour)));
    }

    @Override
    public ResponseEntity<SportResponse> createSport(final SportRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.create(request)));
    }

    @Override
    public ResponseEntity<SportResponse> deleteSport(Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
