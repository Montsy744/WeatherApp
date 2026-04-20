package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.CityInfo;
import nextoo.academy.weathersport.dto.response.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final ApiWeatherService apiWeatherService;
    private final Data data;

    public CityWeatherResponse getWeatherResponse(final String cityName) {
        final CityWeatherDTO cityWeatherDto = apiWeatherService.getApiData(cityName);
        return new CityWeatherResponse(
            getCityInfo(cityWeatherDto),
            getDaysInfo(cityWeatherDto)
        );
    }

    public CityWeatherResponse getWeatherResponse() {
        final CityWeatherDTO cityWeatherDto = apiWeatherService.getApiData(data.getCityName().get());
        return new CityWeatherResponse(
                getCityInfo(cityWeatherDto),
                getDaysInfo(cityWeatherDto, data.getHowMuchDays().get())
        );
    }

    private CityInfo getCityInfo(final CityWeatherDTO cityWeatherDto) {
        return CityInfo.from(cityWeatherDto.city_info());
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherDTO cityWeatherDto) {
        return cityWeatherDto
                .getDays()
                .stream()
                .map(day -> DayInfoResponse.from(day, ConstantUtils.IS_SUNDAY))
                .sorted(Comparator.comparing(DayInfoResponse::date))
                .collect(Collectors.toMap(
                        DayInfoResponse::day,
                        d -> d,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherDTO cityWeatherDto, final Integer daysCount) {
        return cityWeatherDto
                .getDays()
                .stream()
                .map(day -> DayInfoResponse.from(day, ConstantUtils.IS_SUNDAY))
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
