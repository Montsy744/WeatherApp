package nextoo.academy.weathersport.rest.previsionmeteo.client;

import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface WeatherClient {

    @GetExchange("/{cityName}")
    CityWeatherApiResponse getCityWeather(@PathVariable final String cityName);
}
