package nextoo.academy.weathersport.service.api.weather;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.HourInfoDto;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherSportResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RainyDaysService {
    private final ApiWeatherService weatherApiService;
    private final Data data;


    public CityWeatherSportResponse getRainyDays(final String cityName) {
        final CityWeatherApiResponse cityWeatherApiResponse = weatherApiService.getApiData(cityName);
        return new CityWeatherSportResponse(
                getCityInfo(cityWeatherApiResponse),
                getDayRainyInfo(cityWeatherApiResponse)
        );
    }

    public CityWeatherSportResponse getRainyDays() {
        final CityWeatherApiResponse cityWeatherApiResponse = weatherApiService.getApiData(data.getCityName());
        return new CityWeatherSportResponse(
                getCityInfo(cityWeatherApiResponse),
                getDayRainyInfo(cityWeatherApiResponse)
        );
    }

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CityInfoDto.from(cityWeatherApiResponse.cityInfo());
    }

    private Map<String, DayInfoResponse> getDayRainyInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return cityWeatherApiResponse.days()
                .stream()
                .map(DayInfoResponse::from)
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
        Optional<HourInfoDto> rainyDay = dayInfo.hours().values().stream()
                .filter(hourInfoDto -> hourInfoDto instanceof HourInfoDto rainy && rainy.precipitation() > 0.0 )
                .findFirst();
        return rainyDay.isPresent();
    }
}
