package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import java.util.Map;

public interface RainyDaysService {
    CityWeatherResponse getRainyDays(final String cityName);
    CityWeatherResponse getRainyDays();

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return null;
    }

    private Map<String, DayInfoResponse> getDayRainyInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return null;
    }

    private boolean containsRainyDay(final DayInfoResponse dayInfo) {
        return false;
    }
}
