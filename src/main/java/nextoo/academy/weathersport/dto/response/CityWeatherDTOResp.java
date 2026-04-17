package nextoo.academy.weathersport.dto.response;

import java.util.List;

public record CityWeatherDTOResp(
        CityInfoDTOResp cityInfoDTOResp,
        List<DayInfoDTOResp> days
) {}
