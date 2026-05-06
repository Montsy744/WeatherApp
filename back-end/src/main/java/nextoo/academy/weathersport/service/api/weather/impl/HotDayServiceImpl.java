package nextoo.academy.weathersport.service.api.weather.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.api.weather.HotDayService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HotDayServiceImpl implements HotDayService {

    private final ApiWeatherService apiService;
    private final Data data;

    public DayInfoResponse getMustHotDay(final String cityName) {
        final CityWeatherApiResponse cityWeatherApiResponse = apiService.getApiData(cityName);
        return getDayInfoResponse(cityWeatherApiResponse);
    }

    public DayInfoResponse getMustHotDay() {
        final CityWeatherApiResponse cityWeatherApiResponse = apiService.getApiData(data.getCityName());
        return getDayInfoResponse(cityWeatherApiResponse);
    }

    private DayInfoResponse getDayInfoResponse(CityWeatherApiResponse cityWeatherApiResponse) {
        final Optional<DayInfoResponse> responseMaxTemp = cityWeatherApiResponse.days()
                .stream()
                .map(DayInfoResponse::from)
                .max(Comparator.comparing(DayInfoResponse::temperatureMax)
                        .thenComparing(DayInfoResponse::date));
        if(responseMaxTemp.isEmpty()) {
            throw new NotFoundException(ConstantUtils.ERROR_FAIL_HOT_DAY_EXCEPTION);
        }
        return responseMaxTemp.get();
    }
}
