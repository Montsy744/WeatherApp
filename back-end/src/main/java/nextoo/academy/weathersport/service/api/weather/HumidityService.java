package nextoo.academy.weathersport.service.api.weather;

import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import java.util.Map;

public interface HumidityService {
    HumidityResponse getHumidityStat(final String cityName);
    HumidityResponse getHumidityStat();

    private Integer getActualHumidity(final CityWeatherApiResponse apiResponse) {
        return null;
    }

    private Map<String, Double> getStatWeek(final CityWeatherApiResponse apiResponse) {
        return null;
    }

    private Map<String, Double> getStatWeek(final CityWeatherApiResponse apiResponse, final Integer numberDays) {
        return null;
    }

    private Double getAvg(final CityWeatherApiResponse.FcstDayDTO day) {
        return null;
    }

    private DayInfoResponse getDriedDay(final CityWeatherApiResponse apiResponse) {
        return null;
    }
}
