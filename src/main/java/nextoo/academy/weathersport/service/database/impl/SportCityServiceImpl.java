package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.model.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.SportInfoDayDto;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.database.SportCityService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SportCityServiceImpl implements SportCityService {

    private final ApiWeatherService apiWeatherService;
    private final SportRepository sportRepository;

    public SportCityWeatherResponse getByCityNameDate(final String cityName, final String date) {
        final CityWeatherApiResponse cityWeatherApiResponse = apiWeatherService.getApiData(cityName);
        final CityWeatherApiResponse.FcstDayDTO fcstDay = getFcstDay(cityWeatherApiResponse, date);

        Map<String, List<SportEntity>> sportsByHour = fcstDay.hourlyData().entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> calculateSportsForHour(entry.getValue())
                ));

        return new SportCityWeatherResponse(
                getCityInfo(cityWeatherApiResponse),
                SportInfoDayDto.from(fcstDay, sportsByHour)
        );
    }

    public SportInfoHourResponse getByCityNameHour(final String cityName, final String date, final String hour) {
        final CityWeatherApiResponse cityWeatherApiResponse = apiWeatherService.getApiData(cityName);
        final CityWeatherApiResponse.FcstDayDTO fcstDay = getFcstDay(cityWeatherApiResponse, date);

        final CityWeatherApiResponse.HourlyDataDTO hourDto = fcstDay.hourlyData().get(hour);
        if(ObjectUtils.isEmpty(hourDto)) {
            throw new NotFoundException("L'heure " + hour + " n'a pas été trouvé dans nos server. utilisez le format : 0H00");
        }

        return new SportInfoHourResponse(
                hour,
                calculateSportsForHour(hourDto).stream().map(SportResponse::from).toList()
        );
    }

    private CityWeatherApiResponse.FcstDayDTO getFcstDay(final CityWeatherApiResponse cityWeatherApiResponse, final String date) {
        return cityWeatherApiResponse
                .days()
                .stream()
                .filter(day -> day.date().equals(date))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("La date " + date + " n'a pas été trouvé dans nos server. utilisez le format : jj.mm.yyyy"));
    }

    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return CityInfoDto.from(cityWeatherApiResponse.cityInfo());
    }

    private List<SportEntity> calculateSportsForHour(final CityWeatherApiResponse.HourlyDataDTO hourDetail) {
        final List<WeatherType> hourWheatherType = new ArrayList<>();
        if (hourDetail.APCPsfc() == 0) {
            hourWheatherType.add(WeatherType.SUN);
        } else if(hourDetail.ISSNOW() == 0) {
            hourWheatherType.add(WeatherType.RAIN);
        } else {
            hourWheatherType.add(WeatherType.SNOW);
        }
        if(hourDetail.WNDSPD10m() >= 50) {
            hourWheatherType.add(WeatherType.WIND);
        }
        return sportRepository.findByPreferencesWeatherTypeIn(hourWheatherType);
    }
}
