package nextoo.academy.weathersport.business.rest.previsionmeteo;

import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import nextoo.academy.weathersport.exception.CallApiFailException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ApiWeatherService {

    @Value("${api.previsionMeteo.root.url}")
    private String api_path;

    public CityWeatherDTO getApiData(final String cityName)  {
        try {
            WebClient client = WebClient.create(api_path);

            return client.get()
                    .uri(uriBuilder -> uriBuilder.pathSegment(cityName.toLowerCase()).build())
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, response ->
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
