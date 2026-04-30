package nextoo.academy.weathersport.dto.response.api.weather;

import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.CurrentConditionDto;

import java.util.Map;

public record CityWeatherResponse(
        CityInfoDto cityInfoDto,
        CurrentConditionDto currentCondition,
        Map<String, DayInfoResponse> days
) {}
