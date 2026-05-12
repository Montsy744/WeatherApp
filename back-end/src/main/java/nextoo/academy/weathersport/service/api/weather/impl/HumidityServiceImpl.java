package nextoo.academy.weathersport.service.api.weather.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.exception.AvgCalculeException;
import nextoo.academy.weathersport.service.api.weather.HumidityService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HumidityServiceImpl implements HumidityService {

    private final ApiWeatherService service;
    private final Data data;

    public HumidityResponse getHumidityStat(final String cityName) {
        final CityWeatherApiResponse apiResponse = service.getApiData(cityName);
        return new HumidityResponse(
                getActualHumidity(apiResponse),
                getStatWeek(apiResponse),
                getDriedDay(apiResponse)
        );
    }

    public HumidityResponse getHumidityStat() {
        final CityWeatherApiResponse apiResponse = service.getApiData(data.getCityName());
        return new HumidityResponse(
                getActualHumidity(apiResponse),
                getStatWeek(apiResponse, data.getHowMuchDays()),
                getDriedDay(apiResponse)
        );
    }

    private Integer getActualHumidity(final CityWeatherApiResponse apiResponse) {
        return apiResponse.currentCondition().humidity();
    }

    private Map<String, Double> getStatWeek(final CityWeatherApiResponse apiResponse) {
            return apiResponse.days().stream()
                    .filter(day -> day != null && day.hourlyData() != null)
                    .collect(Collectors.toMap(
                            CityWeatherApiResponse.FcstDayDTO::date,
                            this::getAvg
                    ));
    }

    private Map<String, Double> getStatWeek(final CityWeatherApiResponse apiResponse, final Integer numberDays) {
        return apiResponse.days().stream()
                .filter(day -> day != null && day.hourlyData() != null)
                .limit(numberDays)
                .collect(Collectors.toMap(
                        CityWeatherApiResponse.FcstDayDTO::date,
                        this::getAvg
                ));
    }

    private Double getAvg(final CityWeatherApiResponse.FcstDayDTO day) {
        final OptionalDouble avg = day.hourlyData().values().stream()
                .filter(h -> !ObjectUtils.isEmpty(h.RH2m()))
                .mapToInt(CityWeatherApiResponse.HourlyDataDTO::RH2m)
                .average();

        if(avg.isEmpty()) {
            throw new AvgCalculeException(ConstantUtils.ERROR_FAIL_AVG);
        }
        return avg.getAsDouble();
    }

    private DayInfoResponse getDriedDay(final CityWeatherApiResponse apiResponse) {
        final CityWeatherApiResponse.FcstDayDTO[] min = {apiResponse.days().get(0)};
        apiResponse.days()
                .forEach(day -> {
                    if (getAvg(day) < getAvg(min[0])) {
                        min[0] = day;
                    }
                });
        return DayInfoResponse.from(min[0]);
    }


}
