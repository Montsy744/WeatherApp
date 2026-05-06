package nextoo.academy.weathersport.rest.previsionmeteo;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.rest.previsionmeteo.client.WeatherClient;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.exception.CallApiFailException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApiWeatherService {

    private final WeatherClient weatherClient;

    public CityWeatherApiResponse getApiData(final String cityName) {
        try {
            return weatherClient.getCityWeather(cityName.toLowerCase());
        } catch (final Exception e) {
            throw new CallApiFailException(e.getMessage());
        }
    }
}
