package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.CityInfo;
import nextoo.academy.weathersport.dto.HourInfoRainy;
import nextoo.academy.weathersport.dto.definition.HourInfo;
import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RainyDaysService {
    private final ApiWeatherService weatherApiService;
    private final Data data;


    public CityWeatherResponse getRainyDays(final String cityName) {
        final CityWeatherDTO cityWeatherDTO = weatherApiService.getApiData(cityName);
        return new CityWeatherResponse(
                getCityInfo(cityWeatherDTO),
                getDayRainyInfo(cityWeatherDTO)
        );
    }

    public CityWeatherResponse getRainyDays() {
        final CityWeatherDTO cityWeatherDTO = weatherApiService.getApiData(data.getCityName());
        return new CityWeatherResponse(
                getCityInfo(cityWeatherDTO),
                getDayRainyInfo(cityWeatherDTO)
        );
    }

    private CityInfo getCityInfo(final CityWeatherDTO cityWeatherDto) {
        return CityInfo.from(cityWeatherDto.city_info());
    }

    private Map<String, DayInfoResponse> getDayRainyInfo(final CityWeatherDTO cityWeatherDTO) {
        return cityWeatherDTO.getDays()
                .stream()
                .map(day -> DayInfoResponse.from(day, ConstantUtils.IS_RAINY))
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
        Optional<HourInfo> rainyDay = dayInfo.hours().values().stream()
                .filter(hourInfo -> hourInfo instanceof HourInfoRainy rainy && rainy.precipitation() > 0.0 )
                .findFirst();
        return rainyDay.isPresent();
    }
}
