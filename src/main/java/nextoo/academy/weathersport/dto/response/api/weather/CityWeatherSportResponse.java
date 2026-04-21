package nextoo.academy.weathersport.dto.response.api.weather;

import nextoo.academy.weathersport.dto.CityInfoDto;

import java.util.Map;

public record CityWeatherSportResponse(
        CityInfoDto cityInfoDto,
        Map<String, DayInfoResponse> days
) {}
