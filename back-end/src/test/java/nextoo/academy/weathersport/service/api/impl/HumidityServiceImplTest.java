package nextoo.academy.weathersport.service.api.impl;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.exception.AvgCalculeException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.api.weather.impl.HumidityServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HumidityServiceImplTest {

    @Mock private ApiWeatherService service;
    @Mock private Data data;

    @InjectMocks private HumidityServiceImpl humidityService;

    private CityWeatherApiResponse.CityInfoDTO cityInfo;
    private CityWeatherApiResponse.CurrentConditionApiDto currentCondition;
    private CityWeatherApiResponse.FcstDayDTO dayWithHumidity;
    private CityWeatherApiResponse.FcstDayDTO drierDay;

    @BeforeEach
    void setUp() {
        cityInfo = new CityWeatherApiResponse.CityInfoDTO("Paris", "FR", "06:00", "20:00");

        currentCondition = new CityWeatherApiResponse.CurrentConditionApiDto(
                "01.01.2025", "12:00", 15, 10, 20, "N",
                1013.0, 60, "Sunny", "sunny", "icon.png", "icon_big.png"
        );

        final CityWeatherApiResponse.HourlyDataDTO humidHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Cloudy", 12, 80, 0.0, 10, 0
        );
        dayWithHumidity = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Cloudy", Map.of("1200", humidHour)
        );

        final CityWeatherApiResponse.HourlyDataDTO drierHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Sunny", 15, 30, 0.0, 10, 0
        );
        drierDay = new CityWeatherApiResponse.FcstDayDTO(
                "02.01.2025", "Mardi", 8, 18, "Sunny", Map.of("1200", drierHour)
        );
    }

    @Test
    void getHumidityStat_withCityName_shouldReturnHumidityResponse() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dayWithHumidity, drierDay, null, null, null
        );
        when(service.getApiData("Paris")).thenReturn(apiResponse);

        final HumidityResponse result = humidityService.getHumidityStat("Paris");

        assertNotNull(result);
        assertEquals(60, result.actualHumidity());
        assertNotNull(result.humidityAverage());
        assertNotNull(result.driedDay());
        verify(service).getApiData("Paris");
    }

    @Test
    void getHumidityStat_withoutParams_shouldUseDataValues() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dayWithHumidity, drierDay, null, null, null
        );
        when(data.getCityName()).thenReturn("Paris");
        when(data.getHowMuchDays()).thenReturn(2);
        when(service.getApiData("Paris")).thenReturn(apiResponse);

        final HumidityResponse result = humidityService.getHumidityStat();

        assertNotNull(result);
        assertEquals(60, result.actualHumidity());
        verify(data).getCityName();
        verify(data).getHowMuchDays();
    }

    @Test
    void getHumidityStat_withHowMuchDays_shouldLimitDays() {
        final CityWeatherApiResponse.HourlyDataDTO hour = new CityWeatherApiResponse.HourlyDataDTO(
                "Sunny", 15, 50, 0.0, 10, 0
        );
        final CityWeatherApiResponse.FcstDayDTO day3 = new CityWeatherApiResponse.FcstDayDTO(
                "03.01.2025", "Mercredi", 5, 15, "Sunny", Map.of("1200", hour)
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dayWithHumidity, drierDay, day3, null, null
        );
        when(data.getCityName()).thenReturn("Paris");
        when(data.getHowMuchDays()).thenReturn(2);
        when(service.getApiData("Paris")).thenReturn(apiResponse);

        final HumidityResponse result = humidityService.getHumidityStat();

        assertEquals(2, result.humidityAverage().size());
    }

    @Test
    void getHumidityStat_shouldReturnDriedDay() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dayWithHumidity, drierDay, null, null, null
        );
        when(service.getApiData("Paris")).thenReturn(apiResponse);

        final HumidityResponse result = humidityService.getHumidityStat("Paris");

        // drierDay a RH2m=30, dayWithHumidity a RH2m=80 → drierDay doit être retourné
        assertEquals("Mardi", result.driedDay().day());
    }

    @Test
    void getHumidityStat_emptyHourlyData_shouldThrowAvgCalculeException() {
        final CityWeatherApiResponse.FcstDayDTO emptyHoursDay = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Sunny", Map.of()
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, emptyHoursDay, null, null, null, null
        );
        when(service.getApiData("Paris")).thenReturn(apiResponse);

        assertThrows(AvgCalculeException.class, () -> humidityService.getHumidityStat("Paris"));
    }


    @Test
    void getHumidityStat_noCityName_shouldThrowNotFoundException() {
        when(data.getCityName()).thenThrow(new NotFoundException(""));

        assertThrows(NotFoundException.class, () -> humidityService.getHumidityStat());
    }

}
