package nextoo.academy.weathersport.dto.response;

import java.time.LocalDate;
import java.util.Map;

public record DayInfoDTOResp(
        String day,
        LocalDate date,
        Integer temperatureMin,
        Integer temperatureMax,
        String condition,
        Map<String, HourInfoDTOResp> allHour
) {}
