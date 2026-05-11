package nextoo.academy.weathersport.service.database.impl;


import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportCityWeatherResponse;
import nextoo.academy.weathersport.dto.response.database.SportInfoHourResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.database.LicenceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class SportServiceImplTest {

    @Mock private LicenceService licenseService;
    @Mock private SportRepository repository;
    @Mock private ApiWeatherService apiWeatherService;
    @InjectMocks private SportServiceImpl sportService;

    private SportRequest request;
    private SportEntity rugby;
    private SportEntity basket;
    private List<SportEntity> allSports;

    private SportBasicResponse rugbyBasicResponse;
    private SportBasicResponse basketBasicResponse;

    private SportResponse rugbyResponse;
    private SportResponse basketResponse;

    private PreferenceEntity preferenceEntity;


    @BeforeEach
    void setUp() {
        final List<WeatherType> preferences = new ArrayList<>(List.of(WeatherType.values()));
        request = new SportRequest("Rugby", false, true, preferences);
        rugby = SportEntity.from("Rugby", false, true, new ArrayList<>());
        rugby.setId(2);
        basket = SportEntity.from("basket", true, false, new ArrayList<>());
        basket.setId(3);
        allSports = List.of(rugby, basket);
        rugbyBasicResponse = SportBasicResponse.from(rugby);
        basketBasicResponse = SportBasicResponse.from(basket);
        rugbyResponse = SportResponse.from(rugby);
        basketResponse = SportResponse.from(basket);
        preferenceEntity = PreferenceEntity.from(rugby, WeatherType.SUN);
    }

    @Test
    void getAllSports_shouldReturnAllSports() {
        when(repository.findAll()).thenReturn(allSports);
        assertEquals(List.of(rugbyBasicResponse, basketBasicResponse), sportService.getAllSports());
    }

    @Test
    void findByIndoorTrue_shouldReturnListOfSport() {
        when(repository.findByIndoorTrue()).thenReturn(List.of(basket));
        assertEquals(List.of(basketBasicResponse), sportService.findByIndoorTrue());
    }

    @Test
    void getByPreference_shouldReturnListOfSport() {
        when(repository.findByPreferencesWeatherTypeIn(anyList())).thenReturn(allSports);
        assertEquals(List.of(rugbyResponse, basketResponse), sportService.getByPreference(List.of(WeatherType.SUN)));
    }

    @Test
    void getByPreferenceInOut_shouldReturnIndoorSports_whenIndoorProvided() {
        when(repository.findByPreferencesWeatherTypeInAndIndoorTrue(anyList()))
                .thenReturn(List.of(basket));

        final List<SportResponse> result = sportService.getByPreferenceInOut(
                List.of(WeatherType.SUN), InOutdoorType.INDOOR, null
        );

        assertEquals(List.of(basketResponse), result);
    }

    @Test
    void getByPreferenceInOut_shouldFallbackToOut_whenInIsNull() {
        when(repository.findByPreferencesWeatherTypeInAndOutdoorTrue(anyList()))
                .thenReturn(List.of(rugby));

        final List<SportResponse> result = sportService.getByPreferenceInOut(
                List.of(WeatherType.SUN), null, InOutdoorType.OUTDOOR
        );

        assertEquals(List.of(rugbyResponse), result);
    }

    @Test
    void getByPreferenceInOut_shouldReturnEmptyList_whenNoSportsFound() {
        when(repository.findByPreferencesWeatherTypeInAndIndoorTrue(anyList()))
                .thenReturn(Collections.emptyList());

        final List<SportResponse> result = sportService.getByPreferenceInOut(
                List.of(WeatherType.SUN), InOutdoorType.INDOOR, null
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void getWeatherType_shouldThrow_FalseArgumentException() {
        assertThrows(FalseArgumentException.class, () -> {
            sportService.getWeatherType("soleil");
        });
    }

    @Test
    void getWeatherType_shouldReturnEnum_whenWeatherIsValid() {
        WeatherType result = sportService.getWeatherType("sun");
        assertThat(result).isEqualTo(WeatherType.SUN);
    }

    @Test
    void getByCityNameDate_shouldReturnResponse_whenSunAndNoWind() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(0.0, 0, 10)  // SUN, no wind
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(repository.findByPreferencesWeatherTypeIn(List.of(WeatherType.SUN))).thenReturn(List.of(rugby));

        final SportCityWeatherResponse result = sportService.getByCityNameDate("Paris", "01.01.2025");

        assertNotNull(result);
        assertEquals("Paris", result.cityInfo().name());
        assertEquals("FR", result.cityInfo().country());
        assertEquals("Lundi", result.dayInfo().day());
    }

    @Test
    void getByCityNameDate_shouldReturnResponse_whenRainAndNoWind() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(1.0, 0, 10)  // RAIN, no wind
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(repository.findByPreferencesWeatherTypeIn(List.of(WeatherType.RAIN))).thenReturn(List.of(basket));

        final SportCityWeatherResponse result = sportService.getByCityNameDate("Paris", "01.01.2025");

        assertNotNull(result);
    }

    @Test
    void getByCityNameDate_shouldReturnResponse_whenSnowAndNoWind() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(1.0, 1, 10)  // SNOW, no wind
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(repository.findByPreferencesWeatherTypeIn(List.of(WeatherType.SNOW))).thenReturn(List.of(rugby));

        final SportCityWeatherResponse result = sportService.getByCityNameDate("Paris", "01.01.2025");

        assertNotNull(result);
    }

    @Test
    void getByCityNameDate_shouldReturnResponse_whenSunAndWind() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(0.0, 0, 50)  // SUN + WIND
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(repository.findByPreferencesWeatherTypeIn(List.of(WeatherType.SUN, WeatherType.WIND))).thenReturn(List.of(rugby));

        final SportCityWeatherResponse result = sportService.getByCityNameDate("Paris", "01.01.2025");

        assertNotNull(result);
    }

    @Test
    void getByCityNameDate_shouldThrowNotFoundException_whenDateNotFound() {
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", Map.of());

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        assertThrows(NotFoundException.class, () ->
                sportService.getByCityNameDate("Paris", "99.99.9999")
        );
    }

    @Test
    void getByCityNameHour_shouldReturnResponse_whenHourFound() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(0.0, 0, 10) // SUN, no wind
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(repository.findByPreferencesWeatherTypeIn(List.of(WeatherType.SUN))).thenReturn(List.of(rugby));

        final SportInfoHourResponse result = sportService.getByCityNameHour("Paris", "01.01.2025", "13:00");

        assertNotNull(result);
        assertEquals("13:00", result.hour());
        assertEquals(List.of(rugbyResponse), result.allSportPossible());
    }

    @Test
    void getByCityNameHour_shouldThrowNotFoundException_whenDateNotFound() {
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", Map.of());

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        assertThrows(NotFoundException.class, () ->
                sportService.getByCityNameHour("Paris", "99.99.9999", "13:00")
        );
    }

    @Test
    void getByCityNameHour_shouldThrowNotFoundException_whenHourNotFound() {
        final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData = Map.of(
                "13:00", buildHourlyData(0.0, 0, 10)
        );
        final CityWeatherApiResponse apiResponse = buildCityWeatherApiResponse("01.01.2025", hourlyData);

        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        assertThrows(NotFoundException.class, () ->
                sportService.getByCityNameHour("Paris", "01.01.2025", "99:00")
        );
    }

    @Test
    void creatSport_shouldCreateAndReturnSport() {
        sportService.create(request);
        verify(repository).save(any(SportEntity.class));
    }

    @Test
    void creatSport_shouldThrowIllegalArgumentException_whenSportAlreadyExists() {
        when(repository.findByName(anyString())).thenReturn(Optional.of(rugby));
        assertThrows(IllegalArgumentException.class, () ->
            sportService.create(request)
        );
    }

    @Test
    void deleteSport_shouldDeleteSport_whenExists() {
        when(repository.findById(any(Integer.class))).thenReturn(Optional.of(rugby));

        sportService.delete(rugby.getId());

        verify(licenseService).deleteAllLicenceBySport(rugby);
        verify(repository).deleteById(rugby.getId());
    }

    @Test
    void deleteSport_shouldThrow_NotFoundException_whenDoesNotExist() {
        when(repository.findById(any(Integer.class))).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> sportService.delete(2));

        verify(repository, never()).deleteById(anyInt());
    }

    @Test
    void findSportByRequestOrThrow_shouldReturnSport() {
        when(repository.findByName(anyString())).thenReturn(Optional.of(rugby));
        assertEquals(rugby, sportService.findSportByRequestOrThrow(new LicenceRequest("Jean", "Carle", "rugby", LocalDate.now(), LocalDate.now().plusYears(1))));
    }

    @Test
    void findSportByRequestOrThrow_shouldThrowNotFoundException_whenDateNotFound() {
        when(repository.findByName(anyString())).thenReturn(Optional.empty());
        LicenceRequest licenceRequest = new LicenceRequest("Jean", "Carle", "rugby", LocalDate.now(), LocalDate.now().plusYears(1));
        assertThrows(NotFoundException.class, () ->
                sportService.findSportByRequestOrThrow(licenceRequest)
        );
    }


    private CityWeatherApiResponse buildCityWeatherApiResponse(final String date, final Map<String, CityWeatherApiResponse.HourlyDataDTO> hourlyData) {
        final CityWeatherApiResponse.CityInfoDTO cityInfo = new CityWeatherApiResponse.CityInfoDTO(
                "Paris", "FR", "06:00", "20:00"
        );
        final CityWeatherApiResponse.FcstDayDTO fcstDay = new CityWeatherApiResponse.FcstDayDTO(
                date, "Lundi", 10, 20, "Sunny", hourlyData
        );
        return new CityWeatherApiResponse(cityInfo, null, fcstDay, null, null, null, null);
    }

    private CityWeatherApiResponse.HourlyDataDTO buildHourlyData(final double apcpSfc, final int isSnow, final int windSpeed) {
        return new CityWeatherApiResponse.HourlyDataDTO("Sunny", 15, 60, apcpSfc, windSpeed, isSnow);
    }
}