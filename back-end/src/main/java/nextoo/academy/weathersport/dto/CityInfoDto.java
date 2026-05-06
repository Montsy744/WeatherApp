package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import java.time.LocalTime;

@Builder
public record CityInfoDto(
        String name,
        String country,
        LocalTime sunrise,
        LocalTime sunset
) {
    public static CityInfoDto from(final CityWeatherApiResponse.CityInfoDTO item) {
        return CityInfoDto.builder()
                .name(item.name())
                .country(item.country())
                .sunrise(LocalTime.parse(item.sunrise()))
                .sunset(LocalTime.parse(item.sunset()))
                .build();
    }
}
