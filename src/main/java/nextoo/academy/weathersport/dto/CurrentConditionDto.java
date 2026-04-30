package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

@Builder
public record CurrentConditionDto(
        String icon
) {
    public static CurrentConditionDto from(CityWeatherApiResponse.CurrentConditionApiDto item) {
        return CurrentConditionDto.builder().icon(item.iconBig()).build();
    }
}
