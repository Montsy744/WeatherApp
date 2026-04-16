package nextoo.academy.weathersport.business.services.external.weatherapp.dto;

public record CityWeatherDto(
        CityInfoDTO city_info,
        CurrentConditionDto current_condition,
        FcstDayDTO fcst_day_0,
        FcstDayDTO fcst_day_1,
        FcstDayDTO fcst_day_2,
        FcstDayDTO fcst_day_3,
        FcstDayDTO fcst_day_4
) {}

