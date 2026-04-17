package nextoo.academy.weathersport.business.rest.previsionmeteo.dto;

import java.util.Map;

public record FcstDayDTO(String date,
                         String day_short,
                         String day_long,
                         Integer tmin,
                         Integer tmax,
                         String condition,
                         String condition_key,
                         String icon,
                         String icon_big,
                         Map<String ,HourlyDataDTO> hourly_data) {
}
