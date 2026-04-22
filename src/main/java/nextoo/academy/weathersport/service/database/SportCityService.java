package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;

import java.util.List;

public interface SportCityService {
    SportCityWeatherResponse getByCityNameDate(final String cityName, final String date);
    SportInfoHourResponse getByCityNameHour(final String cityName, final String date, final String hour);

    private CityWeatherApiResponse.FcstDayDTO getFcstDay(final CityWeatherApiResponse cityWeatherApiResponse, final String date) {
        return null;
    }
    private CityInfoDto getCityInfo(final CityWeatherApiResponse cityWeatherApiResponse) {
        return null;
    }

    private List<SportEntity> calculateSportsForHour(final CityWeatherApiResponse.HourlyDataDTO hourDetail) {
        return null;
    }

}
