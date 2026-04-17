package nextoo.academy.weathersport.dto.response;

import java.time.LocalTime;

public record CityInfoDTOResp(
        String name,
        String country,
        LocalTime sunrise,
        LocalTime sunset
) {}
