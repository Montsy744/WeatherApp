package nextoo.academy.weathersport.service.api.weather;


import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;


public interface WeatherService {
    CityWeatherResponse getWeatherResponse(final String cityName);
    CityWeatherResponse getWeatherResponse();
}
