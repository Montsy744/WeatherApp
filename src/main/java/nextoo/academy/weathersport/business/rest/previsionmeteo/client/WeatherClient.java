package nextoo.academy.weathersport.business.rest.previsionmeteo.client;

import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface WeatherClient {

    @GetExchange("/{cityName}")
    CityWeatherDTO getCityWeather(@PathVariable String cityName);
}
