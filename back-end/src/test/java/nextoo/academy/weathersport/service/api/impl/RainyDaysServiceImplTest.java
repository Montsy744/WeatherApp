package nextoo.academy.weathersport.service.api.impl;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.api.weather.impl.RainyDaysServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class RainyDaysServiceImplTest {
    @Mock private ApiWeatherService apiWeatherService;
    @Mock private Data data;

    @InjectMocks private RainyDaysServiceImpl rainyDaysService;

    private CityWeatherApiResponse.CityInfoDTO cityInfo;
    private CityWeatherApiResponse.CurrentConditionApiDto currentCondition;
    private CityWeatherApiResponse.FcstDayDTO dryDay;
    private CityWeatherApiResponse.FcstDayDTO rainyDay;

    @BeforeEach
    void setUp() {
        cityInfo = new CityWeatherApiResponse.CityInfoDTO("Paris", "FR", "06:00", "20:00");

        currentCondition = new CityWeatherApiResponse.CurrentConditionApiDto(
                "01.01.2025", "12:00", 15, 10, 20, "N",
                1013.0, 60, "Sunny", "sunny", "icon.png", "icon_big.png"
        );

        final CityWeatherApiResponse.HourlyDataDTO dryHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Sunny", 15, 60, 0.0, 10, 0
        );
        dryDay = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Sunny", Map.of("1200", dryHour)
        );

        final CityWeatherApiResponse.HourlyDataDTO rainyHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Rainy", 8, 80, 2.5, 15, 0
        );
        rainyDay = new CityWeatherApiResponse.FcstDayDTO(
                "02.01.2025", "Mardi", 8, 18, "Rainy", Map.of("1200", rainyHour)
        );
    }

    @Test
    void getRainyDays_withCityName_shouldReturnOnlyRainyDays() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dryDay, rainyDay, null, null, null
        );
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays("Paris");

        assertNotNull(result);
        assertEquals("Paris", result.cityInfoDto().name());
        assertEquals("FR", result.cityInfoDto().country());
        assertEquals(15, result.currentCondition().tmp());
        assertEquals(1, result.days().size());
        assertTrue(result.days().containsKey("Mardi"));
        assertFalse(result.days().containsKey("Lundi"));
    }

    @Test
    void getRainyDays_withoutCityName_shouldUseDataCityName() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, rainyDay, null, null, null, null
        );
        when(data.getCityName()).thenReturn("Paris");
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays();

        assertNotNull(result);
        assertEquals("Paris", result.cityInfoDto().name());
        verify(data).getCityName();
        verify(apiWeatherService).getApiData("Paris");
    }

    @Test
    void getRainyDays_noPrecipitation_shouldReturnEmptyDays() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dryDay, null, null, null, null
        );
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays("Paris");

        assertNotNull(result);
        assertTrue(result.days().isEmpty());
    }

    @Test
    void getRainyDays_multipleRainyDays_shouldBeSortedByDate() {
        final CityWeatherApiResponse.HourlyDataDTO rainyHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Rainy", 8, 80, 2.5, 15, 0
        );
        final CityWeatherApiResponse.FcstDayDTO rainyDay2 = new CityWeatherApiResponse.FcstDayDTO(
                "03.01.2025", "Mercredi", 6, 15, "Rainy", Map.of("1200", rainyHour)
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, rainyDay2, rainyDay, null, null, null
        );
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays("Paris");

        assertEquals(2, result.days().size());
        final List<String> keys = new ArrayList<>(result.days().keySet());
        assertEquals("Mardi", keys.get(0));
        assertEquals("Mercredi", keys.get(1));
    }

    @Test
    void getRainyDays_nullHourlyData_shouldNotCrashAndBeExcluded() {
        final CityWeatherApiResponse.FcstDayDTO dayWithNullHours = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Unknown", null
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, dayWithNullHours, null, null, null, null
        );
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays("Paris");

        assertNotNull(result);
        assertTrue(result.days().isEmpty());
    }


    @Test
    void getRainyDays_zeroPrecipitation_shouldNotBeCountedAsRainy() {
        final CityWeatherApiResponse.HourlyDataDTO zeroPrecipHour = new CityWeatherApiResponse.HourlyDataDTO(
                "Cloudy", 12, 70, 0.0, 10, 0
        );
        final CityWeatherApiResponse.FcstDayDTO zeroRainDay = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Cloudy", Map.of("1200", zeroPrecipHour)
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, zeroRainDay, null, null, null, null
        );
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = rainyDaysService.getRainyDays("Paris");

        assertTrue(result.days().isEmpty());
    }
}