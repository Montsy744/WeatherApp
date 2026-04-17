package nextoo.academy.weathersport.business.services.external.weatherapp.dto;

import java.util.ArrayList;
import java.util.List;

public record CityWeatherDTO(
        CityInfoDTO city_info,
        CurrentConditionDTO current_condition,
        FcstDayDTO fcst_day_0,
        FcstDayDTO fcst_day_1,
        FcstDayDTO fcst_day_2,
        FcstDayDTO fcst_day_3,
        FcstDayDTO fcst_day_4
) {
    public List<FcstDayDTO> getDays() {
        List<FcstDayDTO> days = new ArrayList<>();
        days.add(fcst_day_0);
        days.add(fcst_day_1);
        days.add(fcst_day_2);
        days.add(fcst_day_3);
        days.add(fcst_day_4);
        return days;
    }
}

