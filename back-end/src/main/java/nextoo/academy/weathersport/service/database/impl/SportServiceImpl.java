package nextoo.academy.weathersport.service.database.impl;

import jakarta.transaction.Transactional;
import nextoo.academy.weathersport.dto.CityInfoDto;
import nextoo.academy.weathersport.dto.SportInfoDayDto;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.database.LicenceService;
import nextoo.academy.weathersport.service.database.SportService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SportServiceImpl implements SportService {

    private final ApiWeatherService apiWeatherService;
    private final LicenceService licenceService;
    private final SportRepository repository;

    public SportServiceImpl(
            final ApiWeatherService apiWeatherService,
            @Lazy final LicenceService licenceService,
            final SportRepository repository
    ) {
        this.apiWeatherService = apiWeatherService;
        this.licenceService = licenceService;
        this.repository = repository;
    }

    public List<SportBasicResponse> getAllSports() {
        final List<SportEntity> sportEntities = repository.findAll();

        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportBasicResponse> findByIndoorTrue() {
        final List<SportEntity> sportEntities = repository.findByIndoorTrue();

        return sportEntities.stream().map(SportBasicResponse::from).toList();
    }

    public List<SportResponse> getByPreference(final List<WeatherType> weather) {
        return repository.findByPreferencesWeatherTypeIn(weather).stream().map(SportResponse::from).toList();
    }

    public List<SportResponse> getByPreferenceInOut(final List<WeatherType> weathers, final InOutdoorType in, final InOutdoorType out) {

        final InOutdoorType  inOutdoorType = ObjectUtils.isEmpty(in) ? out : in;

        final List<SportEntity> sportEntityList = InOutdoorType.OUTDOOR == inOutdoorType
                ? repository.findByPreferencesWeatherTypeInAndOutdoorTrue(weathers)
                : repository.findByPreferencesWeatherTypeInAndIndoorTrue(weathers);

        return sportEntityList.stream().map(SportResponse::from).toList();
    }


    public WeatherType getWeatherType(final String weather) {
        try  {
            return WeatherType.valueOf(weather.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new FalseArgumentException(ConstantUtils.ERROR_WEATHER_ARGUMENT_GIVEN_IS_FALSE);
        }
    }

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
            throw new NotFoundException(String.format(ConstantUtils.HOUR_NOT_FOUND, hour));
        }

        return new SportInfoHourResponse(
                hour,
                calculateSportsForHour(hourDto).stream().map(SportResponse::from).toList()
        );
    }


    @Override
    @Transactional
    public SportResponse create(final SportRequest request) {

        if(repository.findByName(request.name()).isPresent()) {
            throw new IllegalArgumentException("Ce sport existe déjà");
        }
        final SportEntity sportEntity = SportEntity.from(request.name(), request.indoor(), request.outdoor(), new ArrayList<>());

        sportEntity.getPreferences().addAll(
                request.preferences().stream()
                        .map(p -> PreferenceEntity.from(sportEntity, p))
                        .toList()
        );
        repository.save(sportEntity);
        return SportResponse.from(sportEntity);
    }

    @Override
    @Transactional
    public void delete(final Integer id) {
        final Optional<SportEntity> sport = repository.findById(id);
        if(sport.isEmpty()) {
            throw new NotFoundException(String.format(ConstantUtils.SPORT_NOT_FOUND, id));
        }
        licenceService.deleteAllLicenceBySport(sport.get());
        repository.deleteById(sport.get().getId());
    }

    public SportEntity findSportByRequestOrThrow(final LicenceRequest request) {
        return repository
                .findByName(request.sportName())
                .orElseThrow(() -> new NotFoundException(String.format("Sport introuvable : %s", request.sportName())));
    }

    private CityWeatherApiResponse.FcstDayDTO getFcstDay(final CityWeatherApiResponse cityWeatherApiResponse, final String date) {
        return cityWeatherApiResponse
                .days()
                .stream()
                .filter(day -> day.date().equals(date))
                .findFirst()
                .orElseThrow(() -> new NotFoundException(String.format("La date %s n'a pas été trouvé dans nos serveurs. Utilisez le format : jj.mm.yyyy", date)));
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
        return repository.findByPreferencesWeatherTypeIn(hourWheatherType);
    }

}
