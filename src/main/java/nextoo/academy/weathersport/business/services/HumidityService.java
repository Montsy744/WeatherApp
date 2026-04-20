package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.FcstDayDTO;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.HourlyDataDTO;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.HumidityResponse;
import nextoo.academy.weathersport.exception.AvgCalculeException;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HumidityService {

    private final ApiWeatherService service;
    private final Data data;

    public HumidityResponse getHumidityStat(final String cityName) {
        final CityWeatherDTO apiResponse = service.getApiData(cityName);
        return new HumidityResponse(
                getActualHumidity(apiResponse),
                getStatWeek(apiResponse),
                getDriedDay(apiResponse)
        );
    }

    public HumidityResponse getHumidityStat() {
        final CityWeatherDTO apiResponse = service.getApiData(data.getCityName());
        return new HumidityResponse(
                getActualHumidity(apiResponse),
                getStatWeek(apiResponse, data.getHowMuchDays()),
                getDriedDay(apiResponse)
        );
    }

    private Integer getActualHumidity(final CityWeatherDTO apiResponse) {
        return apiResponse.current_condition().humidity();
    }

    private Map<String, Double> getStatWeek(final CityWeatherDTO apiResponse) {
            return apiResponse.getDays().stream()
                    .filter(day -> day != null && day.hourly_data() != null)
                    .collect(Collectors.toMap(
                            FcstDayDTO::date,
                            this::getAvg
                    ));
    }

    private Map<String, Double> getStatWeek(final CityWeatherDTO apiResponse, final Integer numberDays) {
        return apiResponse.getDays().stream()
                .filter(day -> day != null && day.hourly_data() != null)
                .limit(numberDays)
                .collect(Collectors.toMap(
                        FcstDayDTO::date,
                        this::getAvg
                ));
    }

    private Double getAvg(final FcstDayDTO day) {
        OptionalDouble avg = day.hourly_data().values().stream()
                .filter(h -> h.RH2m() != null)
                .mapToInt(HourlyDataDTO::RH2m)
                .average();

        if(avg.isEmpty()) {
            throw new AvgCalculeException(ConstantUtils.ERROR_FAIL_AVG);
        }
        return avg.getAsDouble();
    }

    private DayInfoResponse getDriedDay(final CityWeatherDTO apiResponse) {
        final FcstDayDTO[] min = {apiResponse.fcst_day_0()};
        apiResponse.getDays()
                .forEach(day -> {
                    if (getAvg(day) < getAvg(min[0])) {
                        min[0] = day;
                    }
                });
        return DayInfoResponse.from(min[0], ConstantUtils.IS_RAINY);
    }


}
