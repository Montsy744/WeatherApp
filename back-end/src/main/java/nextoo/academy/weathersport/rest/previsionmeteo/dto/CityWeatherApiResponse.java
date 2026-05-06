package nextoo.academy.weathersport.rest.previsionmeteo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record CityWeatherApiResponse(
        @JsonProperty("city_info") CityInfoDTO cityInfo,
        @JsonProperty("current_condition") CurrentConditionApiDto currentCondition,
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

    public record CurrentConditionApiDto(
            String date,
            String hour,
            int tmp,
            @JsonProperty("wnd_spd") int wndSpd,
            @JsonProperty("wnd_gust") int wndGust,
            @JsonProperty("wnd_dir") String wndDir,
            double pressure,
            int humidity,
            String condition,
            @JsonProperty("condition_key") String conditionKey,
            String icon,
            @JsonProperty("icon_big") String iconBig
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