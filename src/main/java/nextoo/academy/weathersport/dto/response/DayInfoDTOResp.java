package nextoo.academy.weathersport.dto.response;

import java.time.LocalDate;
import java.util.Map;

public record DayInfoDTOResp(
        String day,
        LocalDate date,
        Integer temperature_min,
        Integer temperature_max,
        String condition,
        Map<String, HourInfoDTOResp> allHour
) {}
