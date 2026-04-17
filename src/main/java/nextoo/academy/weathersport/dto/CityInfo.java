package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityInfoDTO;

import java.time.LocalTime;

@Builder
public record CityInfo(
        String name,
        String country,
        LocalTime sunrise,
        LocalTime sunset
) {
    public static CityInfo from(final CityInfoDTO item) {
        return CityInfo.builder()
                .name(item.name())
                .country(item.country())
                .sunrise(LocalTime.parse(item.sunrise()))
                .sunset(LocalTime.parse(item.sunset()))
                .build();
    }
}
