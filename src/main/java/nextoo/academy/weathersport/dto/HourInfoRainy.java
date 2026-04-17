package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.HourlyDataDTO;
import nextoo.academy.weathersport.dto.definition.HourInfo;

@Builder
public record HourInfoRainy(
        String condition,
        Integer temperature,
        Integer windSpeed,
        Double precipitation,
        Integer humidity
) implements HourInfo {
    public static HourInfoRainy from(final HourlyDataDTO item) {
        return HourInfoRainy.builder()
                .condition(item.CONDITION())
                .temperature(item.TMP2m())
                .windSpeed(item.WNDSPD10m())
                .precipitation(item.APCPsfc())
                .humidity(item.RH2m())
                .build();
    }
}
