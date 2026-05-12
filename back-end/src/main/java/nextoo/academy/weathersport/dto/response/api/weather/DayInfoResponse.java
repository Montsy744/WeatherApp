package nextoo.academy.weathersport.dto.response.api.weather;

import lombok.Builder;
import nextoo.academy.weathersport.dto.HourInfoDto;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.utils.ConstantUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static nextoo.academy.weathersport.utils.ConstantUtils.HOUR_FORMATTER;


@Builder
public record DayInfoResponse(
        String day,
        LocalDate date,
        Integer temperatureMin,
        Integer temperatureMax,
        String condition,
        Map<String, HourInfoDto> hours
) {
    public static DayInfoResponse from(final CityWeatherApiResponse.FcstDayDTO item) {
        return DayInfoResponse.builder()
                .day(item.dayLong())
                .date(LocalDate.parse(item.date(), ConstantUtils.DATE_TIME_FORMATTER))
                .temperatureMin(item.tmin())
                .temperatureMax(item.tmax())
                .condition(item.condition())
                .hours(mapHours(item.hourlyData()))
                .build();
    }

    private static Map<String, HourInfoDto> mapHours(final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData) {
        if (hourlyData == null) return Map.of();
        return hourlyData.entrySet().stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(a -> LocalTime.parse(a.getKey(), HOUR_FORMATTER)))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> HourInfoDto.from(entry.getValue()),
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

    }
}
