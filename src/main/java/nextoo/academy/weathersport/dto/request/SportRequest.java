package nextoo.academy.weathersport.dto.request;

import nextoo.academy.weathersport.bo.WeatherType;

import java.util.List;

public record SportRequest(
        String name,
        boolean indoor,
        boolean outdoor,
        List<WeatherType> preferences
) {}
