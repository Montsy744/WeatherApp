package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.external.weatherapp.WeatherApiService;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityWeatherDTO;
import nextoo.academy.weathersport.business.services.mapper.FcstDayDTOMapper;
import nextoo.academy.weathersport.dto.response.DayInfoDTOResp;
import nextoo.academy.weathersport.error.FailHotDayException;
import nextoo.academy.weathersport.utils.constant.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HotDayService {

    private final WeatherApiService weatherApiService;
    private final FcstDayDTOMapper fcstDayDTOMapper;

    public DayInfoDTOResp getMustHotDay(final String cityName) {
        final CityWeatherDTO cityWeatherDTO = weatherApiService.getCityWeatherAPI(cityName);
        final Optional<DayInfoDTOResp> optional = cityWeatherDTO.getDays()
                .stream()
                .map(fcstDayDTOMapper::toDTOResp)
                .max(Comparator.comparing(DayInfoDTOResp::temperature_max)
                        .thenComparing(DayInfoDTOResp::date));
        if (optional.isPresent()) {
            return optional.get();
        }
        throw new FailHotDayException(ConstantUtils.ERROR_FAIL_HOT_DAY_EXCEPTION);
    }
}
