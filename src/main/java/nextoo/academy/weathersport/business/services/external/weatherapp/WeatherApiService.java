package nextoo.academy.weathersport.business.services.external.weatherapp;

import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityInfoDTO;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityWeatherDto;
import nextoo.academy.weathersport.error.CallApiFailException;
import nextoo.academy.weathersport.utils.ConstantUtil;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class WeatherApiService {

    public CityWeatherDto getCityWeather(final String cityName)  {
        try {
            final HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ConstantUtil.API_PATH + cityName))
                    .method(ConstantUtil.METHODE_GET, HttpRequest.BodyPublishers.noBody())
                    .build();
            final HttpResponse<InputStream> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofInputStream());

            final ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response.body(), CityWeatherDto.class);
        } catch (final IOException | InterruptedException e) {
            throw new CallApiFailException("L'appel a l'api prévision météo n'as pas réussi à abouttir");
        }
    }
}
