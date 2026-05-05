package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

@Builder
public record CurrentConditionDto(
        int tmp,
        String condition,
        String icon
) {
    public static CurrentConditionDto from(CityWeatherApiResponse.CurrentConditionApiDto item) {
        return CurrentConditionDto.builder()
                .tmp(item.tmp())
                .condition(item.condition())
                .icon(item.iconBig())
                .build();
    }
}
