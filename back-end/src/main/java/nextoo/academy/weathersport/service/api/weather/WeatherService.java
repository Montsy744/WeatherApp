package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import java.util.Map;

public interface WeatherService {
    CityWeatherResponse getWeatherResponse(final String cityName);
    CityWeatherResponse getWeatherResponse();

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return null;
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return null;
    }

    private Map<String, DayInfoResponse> getDaysInfo(final CityWeatherApiResponse cityWeatherApiResponse, final Integer daysCount) {
        return null;
    }
}
