package nextoo.academy.weathersport.dto;

import jakarta.annotation.Nullable;
import lombok.Builder;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;


@Builder
public record HourInfoDto(
        String condition,
        Integer temperature,
        Integer windSpeed,
        @Nullable Double precipitation,
        @Nullable Integer humidity
) {
    public static HourInfoDto from(final CityWeatherApiResponse.HourlyDataDTO item) {
        return HourInfoDto.builder()
                .condition(item.CONDITION())
                .temperature(item.TMP2m())
                .windSpeed(item.WNDSPD10m())
                .precipitation(item.APCPsfc() != null ? item.APCPsfc() : null)
                .humidity(item.RH2m() != null ? item.RH2m() : null)
                .build();
    }
}
