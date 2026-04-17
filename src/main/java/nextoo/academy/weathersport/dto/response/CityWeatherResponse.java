package nextoo.academy.weathersport.dto.response;

import nextoo.academy.weathersport.dto.CityInfo;

import java.util.Map;

public record CityWeatherResponse(
        CityInfo cityInfo,
        Map<String, DayInfoResponse> days
) {}
