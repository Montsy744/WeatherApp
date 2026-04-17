package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.HourlyDataDTO;
import nextoo.academy.weathersport.dto.definition.HourInfo;

@Builder
public record HourInfoBase(
        String condition,
        Integer temperature,
        Integer windSpeed
) implements HourInfo {
    public static HourInfoBase from(final HourlyDataDTO item) {
        return HourInfoBase.builder()
                .condition(item.CONDITION())
                .temperature(item.TMP2m())
                .windSpeed(item.WNDSPD10m())
                .build();
    }
}
