package nextoo.academy.weathersport.dto.response.api.weather;

import java.util.Map;

public record HumidityResponse(
        Integer actualHumidity,
        Map<String, Double> humidityAverage,
        DayInfoResponse driedDay
) {}
