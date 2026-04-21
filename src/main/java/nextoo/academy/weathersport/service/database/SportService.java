package nextoo.academy.weathersport.service.database;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.exception.FalseWeatherArgumentException;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SportService {

    private final SportRepository repository;
    private final ListableBeanFactory listableBeanFactory;

    public List<SportBasicResponse> getAllSports() {
        List<SportEntity> sportEntities = repository.findAll();
        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportBasicResponse> findByIndoorTrue() {
        List<SportEntity> sportEntities = repository.findByIndoorTrue();
        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportResponse> getByPreference(final String weather) {
        WeatherType enumType;
        try  {
            enumType = WeatherType.valueOf(weather.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new FalseWeatherArgumentException(ConstantUtils.ERROR_WEATHER_ARGUMENT_GIVEN_IS_FALSE);
        }
        List<SportEntity> sportEntityList = repository.findByPreferencesWeatherType(enumType);
        return sportEntityList.stream().map(SportResponse::from).toList();
    }

}
