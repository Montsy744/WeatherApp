package nextoo.academy.weathersport.rest.previsionmeteo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record CityWeatherApiResponse(
        @JsonProperty("city_info") CityInfoDTO cityInfo,
        @JsonProperty("current_condition") CurrentConditionDTO currentCondition,
        @JsonProperty("fcst_day_0") FcstDayDTO fcstDay0,
        @JsonProperty("fcst_day_1") FcstDayDTO fcstDay1,
        @JsonProperty("fcst_day_2") FcstDayDTO fcstDay2,
        @JsonProperty("fcst_day_3") FcstDayDTO fcstDay3,
        @JsonProperty("fcst_day_4") FcstDayDTO fcstDay4
) {

    public record CityInfoDTO(
            String name,
            String country,
            String sunrise,
            String sunset
    ) {}

    public record CurrentConditionDTO(
            String date,
            LocalTime hour,
            Integer tmp,
            Integer wnd_spd,
            Integer wnd_gust,
            String wnd_dir,
            Double pressure,
            Integer humidity,
            String condition,
            String condition_key,
            String icon,
            String icon_big
    ) {}

    public record FcstDayDTO(
            String date,
            @JsonProperty("day_long") String dayLong,
            Integer tmin,
            Integer tmax,
            String condition,
            @JsonProperty("hourly_data") Map<String, HourlyDataDTO> hourlyData
    ) {}

    public record HourlyDataDTO(
            String CONDITION,
            Integer TMP2m,
            Integer RH2m,
            Double APCPsfc,
            Integer WNDSPD10m,
            Integer ISSNOW
    ) {}

    public List<FcstDayDTO> days() {
        List<FcstDayDTO> days = new ArrayList<>();
        days.add(fcstDay0);
        days.add(fcstDay1);
        days.add(fcstDay2);
        days.add(fcstDay3);
        days.add(fcstDay4);
        return days;
    }
}