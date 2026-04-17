package nextoo.academy.weathersport.business.rest.previsionmeteo;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.rest.previsionmeteo.client.WeatherClient;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import nextoo.academy.weathersport.exception.CallApiFailException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class ApiWeatherService {

    private final WeatherClient weatherClient;

    public CityWeatherDTO getApiData(final String cityName) {
        try {
            return weatherClient.getCityWeather(cityName.toLowerCase());
        } catch (final Exception e) {
            throw new CallApiFailException(e.getMessage());
        }
    }
}
