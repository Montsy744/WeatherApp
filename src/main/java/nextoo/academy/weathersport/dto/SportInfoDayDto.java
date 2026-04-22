package nextoo.academy.weathersport.dto;

import lombok.Builder;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.utils.ConstantUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static nextoo.academy.weathersport.utils.ConstantUtils.HOUR_FORMATTER;

@Builder
public record SportInfoDayDto (
        String day,
        LocalDate date,
        Integer temperatureMin,
        Integer temperatureMax,
        List<SportInfoHourResponse> hours
) {
    public static SportInfoDayDto from(final CityWeatherApiResponse.FcstDayDTO fcstDayDTO, final Map<String, List<SportEntity>> sportsByHour) {
        return SportInfoDayDto.builder()
                .day(fcstDayDTO.dayLong())
                .date(LocalDate.parse(fcstDayDTO.date(), ConstantUtils.DATE_TIME_FORMATTER))
                .temperatureMin(fcstDayDTO.tmin())
                .temperatureMax(fcstDayDTO.tmax())
                .hours(
                        fcstDayDTO.hourlyData().entrySet().stream()
                                .sorted(Comparator.comparing(a -> LocalTime.parse(a.getKey(), HOUR_FORMATTER)))
                                .map(entry -> SportInfoHourResponse.from(entry.getKey(), sportsByHour.get(entry.getKey())))
                                .toList()
                )
                .build();
    }
}
