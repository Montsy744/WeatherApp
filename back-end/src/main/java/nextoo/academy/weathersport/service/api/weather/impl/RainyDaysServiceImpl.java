package nextoo.academy.weathersport.service.api.weather.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.CurrentConditionDto;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.HourInfoDto;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.service.api.weather.RainyDaysService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RainyDaysServiceImpl implements RainyDaysService {
    private final ApiWeatherService weatherApiService;
    private final Data data;


    public CityWeatherResponse getRainyDays(final String cityName) {
        final CityWeatherApiResponse cityWeatherApiResponse = weatherApiService.getApiData(cityName);
        return new CityWeatherResponse(
                getCityInfo(cityWeatherApiResponse),
                getCurrentCondition(cityWeatherApiResponse),
                getDayRainyInfo(cityWeatherApiResponse)
        );
    }

    public CityWeatherResponse getRainyDays() {
        final CityWeatherApiResponse cityWeatherApiResponse = weatherApiService.getApiData(data.getCityName());
        return new CityWeatherResponse(
                getCityInfo(cityWeatherApiResponse),
                getCurrentCondition(cityWeatherApiResponse),
                getDayRainyInfo(cityWeatherApiResponse)
        );
    }

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CityInfoDto.from(cityWeatherApiResponse.cityInfo());
    }
    private CurrentConditionDto getCurrentCondition(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CurrentConditionDto.from(cityWeatherApiResponse.currentCondition());
    }

    private Map<String, DayInfoResponse> getDayRainyInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return cityWeatherApiResponse.days()
                .stream()
                .map(DayInfoResponse::from)
                .filter(Objects::nonNull)
                .filter(this::containsRainyDay)
                .sorted(Comparator.comparing(DayInfoResponse::date))
                .collect(Collectors.toMap(
                         DayInfoResponse::day,
                         d -> d,
                         (a, b) -> a,
                         LinkedHashMap::new
                 ));
    }

    private boolean containsRainyDay(final DayInfoResponse dayInfo) {
        final Optional<HourInfoDto> rainyDay = dayInfo.hours().values().stream()
                .filter(Objects::nonNull)
                .filter(hourInfoDto -> hourInfoDto instanceof HourInfoDto rainy && rainy.precipitation() > 0.0 )
                .findFirst();
        return rainyDay.isPresent();
    }
}
