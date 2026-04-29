package nextoo.academy.weathersport.dto.request;

import nextoo.academy.weathersport.enumeration.WeatherType;

import java.util.List;

public record SportRequest(
        String name,
        boolean indoor,
        boolean outdoor,
        List<WeatherType> preferences
) {}
