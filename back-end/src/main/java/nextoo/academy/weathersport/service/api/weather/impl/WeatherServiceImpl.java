package nextoo.academy.weathersport.service.api.weather.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.CurrentConditionDto;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.service.api.weather.WeatherService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeatherServiceImpl implements WeatherService {

    private final ApiWeatherService apiWeatherService;
    private final Data data;

    public CityWeatherResponse getWeatherResponse(final String cityName) {
        final CityWeatherApiResponse cityWeatherApiResponse = apiWeatherService.getApiData(cityName);
        return new CityWeatherResponse(
            getCityInfo(cityWeatherApiResponse),
            getCurrentCondition(cityWeatherApiResponse),
            getDaysInfo(cityWeatherApiResponse)
        );
    }

    public CityWeatherResponse getWeatherResponse() {
        final CityWeatherApiResponse cityWeatherApiResponse = apiWeatherService.getApiData(data.getCityName());
        return new CityWeatherResponse(
                getCityInfo(cityWeatherApiResponse),
                getCurrentCondition(cityWeatherApiResponse),
                getDaysInfo(cityWeatherApiResponse, data.getHowMuchDays())
        );
    }

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CityInfoDto.from(cityWeatherApiResponse.cityInfo());
    }

    private CurrentConditionDto getCurrentCondition(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CurrentConditionDto.from(cityWeatherApiResponse.currentCondition());
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return cityWeatherApiResponse
                .days()
                .stream()
                .filter(Objects::nonNull)
                .map(DayInfoResponse::from)
                .sorted(Comparator.comparing(DayInfoResponse::date))
                .collect(Collectors.toMap(
                        DayInfoResponse::day,
                        d -> d,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherApiResponse cityWeatherApiResponse, final Integer daysCount) {
        return cityWeatherApiResponse
                .days()
                .stream()
                .filter(Objects::nonNull)
                .map(DayInfoResponse::from)
                .sorted(Comparator.comparing(DayInfoResponse::date))
                .limit(daysCount)
                .collect(Collectors.toMap(
                        DayInfoResponse::day,
                        d -> d,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }
}
