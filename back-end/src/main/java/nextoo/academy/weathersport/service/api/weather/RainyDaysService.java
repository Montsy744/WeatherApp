package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;

public interface RainyDaysService {
    CityWeatherResponse getRainyDays(final String cityName);
    CityWeatherResponse getRainyDays();

}
