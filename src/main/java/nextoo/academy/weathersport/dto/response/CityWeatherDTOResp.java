package nextoo.academy.weathersport.dto.response;

import java.util.Map;

public record CityWeatherDTOResp(
        CityInfoDTOResp cityInfoDTOResp,
        Map<String, DayInfoDTOResp> days
) {}
