package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;

public interface HotDayService {
    DayInfoResponse getMustHotDay(final String cityName);
    DayInfoResponse getMustHotDay();
}
