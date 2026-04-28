package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.bo.InOutdoorType;
import nextoo.academy.weathersport.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.PreferenceEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.database.SportService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SportServiceImpl implements SportService {

    private final SportRepository repository;

    public List<SportBasicResponse> getAllSports() {
        final List<SportEntity> sportEntities = repository.findAll();

        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportBasicResponse> findByIndoorTrue() {
        final List<SportEntity> sportEntities = repository.findByIndoorTrue();

        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportResponse> getByPreference(final String weather) {
        final WeatherType enumType = getWeatherType(weather);
        final List<SportEntity> sportEntityList = repository.findByPreferencesWeatherType(enumType);

        return sportEntityList.stream().map(SportResponse::from).toList();
    }

    public List<SportResponse> getByPreferenceInOut(final String weathers, final String where) {

        final List<String> weatherString = Arrays.stream(weathers.trim().split(",")).toList();
        List<WeatherType> weatherType;
        InOutdoorType  inOutdoorType;
        try  {
            weatherType = weatherString.stream().map(this::getWeatherType).toList();
            inOutdoorType = InOutdoorType.valueOf(where.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new FalseArgumentException(ConstantUtils.ERROR_WEATHER_IN_OUT_ARGUMENT_GIVEN_IS_FALSE + " ---- " + e.getMessage());
        }
        List<SportEntity> sportEntityList;
        if(inOutdoorType == InOutdoorType.OUTDOOR) {
            sportEntityList = repository.findByPreferencesWeatherTypeInAndOutdoorTrue(weatherType);
        } else {
            sportEntityList = repository.findByPreferencesWeatherTypeInAndIndoorTrue(weatherType);
        }
        return sportEntityList.stream().map(SportResponse::from).toList();
    }


    public WeatherType getWeatherType(final String weather) {
        try  {
            return WeatherType.valueOf(weather.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new FalseArgumentException(ConstantUtils.ERROR_WEATHER_ARGUMENT_GIVEN_IS_FALSE);
        }
    }

    @Override
    public SportResponse createSport(final SportRequest request) {
        SportEntity sportEntity = SportEntity.create(request.name(), request.indoor(), request.outdoor(), new ArrayList<>());
        /*request.preferences().forEach(weatherType -> {
            sportEntity.getPreferences().add(PreferenceEntity.create(sportEntity, weatherType));
        });*/

        sportEntity = repository.save(sportEntity);
        return SportResponse.from(sportEntity);
    }

    @Override
    public SportResponse deleteSport(final String name) {
        final Optional<SportEntity> sport = repository.findByName(name);
        if(sport.isEmpty()) {
            throw new NotFoundException("Le sport " + name + " n'existe pas dans la BDD");
        }
        repository.deleteById(sport.get().getId());
        return SportResponse.from(sport.get());
    }

}
