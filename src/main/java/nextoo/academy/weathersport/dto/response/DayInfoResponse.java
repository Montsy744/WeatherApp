package nextoo.academy.weathersport.dto.response;

import lombok.Builder;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.FcstDayDTO;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.HourlyDataDTO;
import nextoo.academy.weathersport.dto.HourInfoBase;
import nextoo.academy.weathersport.dto.HourInfoRainy;
import nextoo.academy.weathersport.dto.definition.HourInfo;
import nextoo.academy.weathersport.utils.ConstantUtils;

import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;


@Builder
public record DayInfoResponse(
        String day,
        LocalDate date,
        Integer temperatureMin,
        Integer temperatureMax,
        String condition,
        Map<String, HourInfo> hours
) {
    public static DayInfoResponse from(final FcstDayDTO item, final boolean isDayRainy) {
        return DayInfoResponse.builder()
                .day(item.day_long())
                .date(LocalDate.parse(item.date(), ConstantUtils.DATE_TIME_FORMATTER))
                .temperatureMin(item.tmin())
                .temperatureMax(item.tmax())
                .condition(item.condition())
                .hours(mapHours(item.hourly_data(), isDayRainy))
                .build();
    }

    private static Map<String, HourInfo> mapHours(final Map<String, HourlyDataDTO> hourlyData, final boolean isDayRainy) {
        if (hourlyData == null) return Map.of();
        if (isDayRainy){
            return hourlyData.entrySet().stream()
                    .collect(Collectors.toMap(
                            Map.Entry::getKey,
                            entry -> HourInfoRainy.from(entry.getValue())
                    ));
        }
        return hourlyData.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> HourInfoBase.from(entry.getValue())
                ));
    }
}
