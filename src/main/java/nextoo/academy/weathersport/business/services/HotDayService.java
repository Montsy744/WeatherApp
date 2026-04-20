package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.business.rest.previsionmeteo.dto.CityWeatherDTO;
import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.DayInfoResponse;
import nextoo.academy.weathersport.exception.FailHotDayException;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HotDayService {

    private final ApiWeatherService apiService;
    private final Data data;

    public DayInfoResponse getMustHotDay(final String cityName) {
        final CityWeatherDTO cityWeatherDTO = apiService.getApiData(cityName);
        final Optional<DayInfoResponse> responseMaxTemp = cityWeatherDTO.getDays()
                .stream()
                .map(day -> DayInfoResponse.from(day, ConstantUtils.IS_SUNDAY))
                .max(Comparator.comparing(DayInfoResponse::temperatureMax)
                        .thenComparing(DayInfoResponse::date));
        if(responseMaxTemp.isEmpty()) {
            throw new FailHotDayException(ConstantUtils.ERROR_FAIL_HOT_DAY_EXCEPTION);
        }
        return responseMaxTemp.get();
    }

    public DayInfoResponse getMustHotDay() {
        final CityWeatherDTO cityWeatherDTO = apiService.getApiData(data.getCityName());
        final Optional<DayInfoResponse> responseMaxTemp = cityWeatherDTO.getDays()
                .stream()
                .map(day -> DayInfoResponse.from(day, ConstantUtils.IS_SUNDAY))
                .max(Comparator.comparing(DayInfoResponse::temperatureMax)
                        .thenComparing(DayInfoResponse::date));
        if(responseMaxTemp.isEmpty()) {
            throw new FailHotDayException(ConstantUtils.ERROR_FAIL_HOT_DAY_EXCEPTION);
        }
        return responseMaxTemp.get();
    }
}
