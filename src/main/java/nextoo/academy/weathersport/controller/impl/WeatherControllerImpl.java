package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.service.api.weather.impl.HotDayServiceImpl;
import nextoo.academy.weathersport.service.api.weather.impl.HumidityServiceImpl;
import nextoo.academy.weathersport.service.api.weather.impl.RainyDaysServiceImpl;
import nextoo.academy.weathersport.service.api.weather.impl.WeatherServiceImpl;
import nextoo.academy.weathersport.controller.WeatherController;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WeatherControllerImpl implements WeatherController {

    private final WeatherServiceImpl weatherServiceImpl;
    private final RainyDaysServiceImpl rainyDaysServiceImpl;
    private final HumidityServiceImpl humidityServiceImpl;
    private final HotDayServiceImpl hotDayService;

    public ResponseEntity<CityWeatherResponse> getByCityName(@PathVariable final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(weatherServiceImpl.getWeatherResponse(cityName)));
    }

    public ResponseEntity<CityWeatherResponse> getDefault() {
        return ResponseEntity.of(Optional.ofNullable(weatherServiceImpl.getWeatherResponse()));
    }

    @Override
    public ResponseEntity<CityWeatherResponse> getByCityNameRainy(String cityName) {
        return ResponseEntity.of(Optional.ofNullable(rainyDaysServiceImpl.getRainyDays(cityName)));
    }

    @Override
    public ResponseEntity<CityWeatherResponse> getDefaultRainy() {
        return ResponseEntity.of(Optional.ofNullable(rainyDaysServiceImpl.getRainyDays()));
    }

    @Override
    public ResponseEntity<HumidityResponse> getByCityNameHumidity(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(humidityServiceImpl.getHumidityStat(cityName)));
    }

    @Override
    public ResponseEntity<HumidityResponse> getDefaultHumidity() {
        return ResponseEntity.of(Optional.ofNullable(humidityServiceImpl.getHumidityStat()));
    }

    @Override
    public ResponseEntity<DayInfoResponse> getByCityNameHotDay(final String cityName) {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay(cityName)));
    }

    @Override
    public ResponseEntity<DayInfoResponse> getDefaultHotDay() {
        return ResponseEntity.of(Optional.ofNullable(hotDayService.getMustHotDay()));
    }
}
