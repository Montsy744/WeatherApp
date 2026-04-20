package nextoo.academy.weathersport.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigurationApp {

    @Bean( name = "Data" )
    public Data getData() {
        return Data.getInstance();
    }

}
