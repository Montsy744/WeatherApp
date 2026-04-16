package nextoo.academy.weathersport.business.services.external.weatherapp.dto;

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
