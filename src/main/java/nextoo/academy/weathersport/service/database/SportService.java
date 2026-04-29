package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;

import java.util.List;

public interface SportService {
    List<SportBasicResponse> getAllSports();
    List<SportBasicResponse> findByIndoorTrue();
    List<SportResponse> getByPreference(final List<WeatherType> weather);
    List<SportResponse> getByPreferenceInOut(final List<WeatherType> weathers, final InOutdoorType in, final InOutdoorType out);
    SportCityWeatherResponse getByCityNameDate(final String cityName, final String date);
    SportInfoHourResponse getByCityNameHour(final String cityName, final String date, final String hour);
    SportResponse create(final SportRequest request);
    void delete(final Integer id);
    SportEntity findSportByRequestOrThrow(final LicenceRequest request);
}
