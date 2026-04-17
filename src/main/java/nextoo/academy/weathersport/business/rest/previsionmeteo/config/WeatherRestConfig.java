package nextoo.academy.weathersport.business.rest.previsionmeteo.config;

import nextoo.academy.weathersport.business.rest.previsionmeteo.client.WeatherClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class WeatherRestConfig {
    @Value("${api.previsionMeteo.root.url}")
    private String apiPath;

    @Bean
    public WebClient weatherWebClient() {
        return WebClient.builder()
                .baseUrl(apiPath)
                .build();
    }

    @Bean
    public WeatherClient weatherClient(final WebClient weatherWebClient) {
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(WebClientAdapter.create(weatherWebClient))
                .build();
        return factory.createClient(WeatherClient.class);
    }

}
