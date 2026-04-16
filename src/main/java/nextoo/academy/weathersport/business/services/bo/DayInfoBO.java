package nextoo.academy.weathersport.business.services.bo;

import java.time.LocalDate;
import java.util.Map;

public record DayInfoBO(
        String day,
        LocalDate date,
        Integer temperatureMin,
        Integer temperatureMax,
        String condition,
        Map<String, HourInfoBo> allHour
) {}
