package nextoo.academy.weathersport.service.api.impl;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.api.weather.impl.HotDayServiceImpl;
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
class HotDayServiceImplTest {

    @Mock private ApiWeatherService apiService;
    @Mock private Data data;

    @InjectMocks private HotDayServiceImpl hotDayService;

    private CityWeatherApiResponse.CityInfoDTO cityInfo;
    private CityWeatherApiResponse.CurrentConditionApiDto currentCondition;
    private CityWeatherApiResponse.FcstDayDTO coldDay;
    private CityWeatherApiResponse.FcstDayDTO hotDay;

    @BeforeEach
    void setUp() {
        cityInfo = new CityWeatherApiResponse.CityInfoDTO("Paris", "FR", "06:00", "20:00");

        currentCondition = new CityWeatherApiResponse.CurrentConditionApiDto(
                "01.01.2025", "12:00", 15, 10, 20, "N",
                1013.0, 60, "Sunny", "sunny", "icon.png", "icon_big.png"
        );

        coldDay = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 5, 10, "Cloudy", Map.of()
        );

        hotDay = new CityWeatherApiResponse.FcstDayDTO(
                "02.01.2025", "Mardi", 15, 35, "Sunny", Map.of()
        );
    }

    @Test
    void getMustHotDay_withCityName_shouldReturnHottestDay() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, coldDay, hotDay, null, null, null
        );
        when(apiService.getApiData("Paris")).thenReturn(apiResponse);

        final DayInfoResponse result = hotDayService.getMustHotDay("Paris");

        assertNotNull(result);
        assertEquals("Mardi", result.day());
        assertEquals(35, result.temperatureMax());
        verify(apiService).getApiData("Paris");
    }

    @Test
    void getMustHotDay_withoutParams_shouldUseDataCityName() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, coldDay, hotDay, null, null, null
        );
        when(data.getCityName()).thenReturn("Paris");
        when(apiService.getApiData("Paris")).thenReturn(apiResponse);

        final DayInfoResponse result = hotDayService.getMustHotDay();

        assertNotNull(result);
        assertEquals("Mardi", result.day());
        verify(data).getCityName();
        verify(apiService).getApiData("Paris");
    }

    @Test
    void getMustHotDay_sameTmax_shouldReturnLatestDate() {
        final CityWeatherApiResponse.FcstDayDTO day1 = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 30, "Sunny", Map.of()
        );
        final CityWeatherApiResponse.FcstDayDTO day2 = new CityWeatherApiResponse.FcstDayDTO(
                "02.01.2025", "Mardi", 10, 30, "Sunny", Map.of()
        );
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, day1, day2, null, null, null
        );
        when(apiService.getApiData("Paris")).thenReturn(apiResponse);

        final DayInfoResponse result = hotDayService.getMustHotDay("Paris");

        assertEquals("Mardi", result.day());
    }

    @Test
    void getMustHotDay_noDays_shouldThrowNotFoundException() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, null, null, null, null, null
        );
        when(apiService.getApiData("Paris")).thenReturn(apiResponse);

        assertThrows(NotFoundException.class, () -> hotDayService.getMustHotDay("Paris"));
    }

    @Test
    void getMustHotDay_noCityName_shouldThrowNotFoundException() {
        when(data.getCityName()).thenThrow(new NotFoundException("City name is empty"));

        assertThrows(NotFoundException.class, () -> hotDayService.getMustHotDay());
    }

    @Test
    void getMustHotDay_singleDay_shouldReturnThatDay() {
        final CityWeatherApiResponse apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, hotDay, null, null, null, null
        );
        when(apiService.getApiData("Paris")).thenReturn(apiResponse);

        final DayInfoResponse result = hotDayService.getMustHotDay("Paris");

        assertEquals("Mardi", result.day());
        assertEquals(35, result.temperatureMax());
    }
}
