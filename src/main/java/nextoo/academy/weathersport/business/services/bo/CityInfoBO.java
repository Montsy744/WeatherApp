package nextoo.academy.weathersport.business.services.bo;

import java.time.LocalTime;

public record CityInfoBO(
        String name,
        String country,
        LocalTime sunrise,
        LocalTime sunset
) {}
