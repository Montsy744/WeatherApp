package nextoo.academy.weathersport.business.services.external.weatherapp;

import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityWeatherDTO;
import nextoo.academy.weathersport.error.CallApiFailException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WeatherApiService {

    @Value("${api.previsionMeteo.root.url}")
    private String api_path;

    public CityWeatherDTO getCityWeatherAPI(final String cityName)  {
        try {
            WebClient client = WebClient.create(api_path);

            return client.get()
                    .uri(uriBuilder -> uriBuilder.pathSegment(cityName.toLowerCase()).build())
                    .retrieve()
                    .onStatus(status -> status.isError(), response ->
                            response.bodyToMono(String.class)
                                    .map(body -> new CallApiFailException("API error: " + body))
                    )
                    .bodyToMono(CityWeatherDTO.class)
                    .block();
        } catch (final Exception e) {
            throw new CallApiFailException(e.getMessage());
        }



    }
}
