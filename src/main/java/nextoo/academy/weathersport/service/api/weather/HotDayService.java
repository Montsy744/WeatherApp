package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

public interface HotDayService {
    DayInfoResponse getMustHotDay(final String cityName);
    DayInfoResponse getMustHotDay();

    private DayInfoResponse getDayInfoResponse(CityWeatherApiResponse cityWeatherApiResponse) { return null; }
}
