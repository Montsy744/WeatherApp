package nextoo.academy.weathersport.dto.response.database;

import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.SportInfoDayDto;

public record SportCityWeatherResponse(
        CityInfoDto cityInfo,
        SportInfoDayDto dayInfo
) {}
