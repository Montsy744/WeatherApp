package nextoo.academy.weathersport.business.services;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.FcstDayDTO;
import nextoo.academy.weathersport.dto.response.CityInfoDTOResp;
import nextoo.academy.weathersport.dto.response.CityWeatherDTOResp;
import nextoo.academy.weathersport.dto.response.DayInfoDTOResp;
import nextoo.academy.weathersport.business.services.external.weatherapp.WeatherApiService;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityWeatherDTO;
import nextoo.academy.weathersport.business.services.mapper.CityInfoDtoMapper;
import nextoo.academy.weathersport.business.services.mapper.FcstDayDTOMapper;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CityWeatherService {

    private final WeatherApiService weatherApiService;
    private final CityInfoDtoMapper cityInfoDtoMapper;
    private final FcstDayDTOMapper fcstDayDTOMapper;


    public CityWeatherDTOResp getCityWeatherBO(final String cityName) {
        final CityWeatherDTO cityWeatherDto = weatherApiService.getCityWeatherAPI(cityName);
        return new CityWeatherDTOResp(
            getCityInfoBO(cityWeatherDto),
            getDayInfoBO(cityWeatherDto)
        );
    }

    private CityInfoDTOResp getCityInfoBO(final CityWeatherDTO cityWeatherDto) {
        return cityInfoDtoMapper.toDTOResp(cityWeatherDto.city_info());
    }

    private Map<String, DayInfoDTOResp> getDayInfoBO(final CityWeatherDTO cityWeatherDto) {
        return cityWeatherDto
                .getDays()
                .stream()
                .map(fcstDayDTOMapper::toDTOResp)
                .sorted(Comparator.comparing(DayInfoDTOResp::date))
                .collect(Collectors.toMap(
                        DayInfoDTOResp::day,
                        d -> d,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }
}
