package nextoo.academy.weathersport.service.api.impl;

import nextoo.academy.weathersport.config.Data;
import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.rest.previsionmeteo.ApiWeatherService;
import nextoo.academy.weathersport.rest.previsionmeteo.dto.CityWeatherApiResponse;
import nextoo.academy.weathersport.service.api.weather.impl.WeatherServiceImpl;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceImplTest {

    @Mock private ApiWeatherService apiWeatherService;
    @Mock private Data data;

    @InjectMocks private WeatherServiceImpl weatherService;

    private CityWeatherApiResponse apiResponse;

    @BeforeEach
    void setUp() {
        final CityWeatherApiResponse.CityInfoDTO cityInfo = new CityWeatherApiResponse.CityInfoDTO(
                "Paris", "FR", "06:00", "20:00"
        );
        final CityWeatherApiResponse.CurrentConditionApiDto currentCondition = new CityWeatherApiResponse.CurrentConditionApiDto(
                "01.01.2025", "12:00", 15, 10, 20, "N",
                1013.0, 60, "Sunny", "sunny", "icon.png", "icon_big.png"
        );
        final CityWeatherApiResponse.FcstDayDTO fcstDay0 = new CityWeatherApiResponse.FcstDayDTO(
                "01.01.2025", "Lundi", 10, 20, "Sunny", Map.of()
        );
        final CityWeatherApiResponse.FcstDayDTO fcstDay1 = new CityWeatherApiResponse.FcstDayDTO(
                "02.01.2025", "Mardi", 8, 18, "Cloudy", Map.of()
        );

        apiResponse = new CityWeatherApiResponse(
                cityInfo, currentCondition, fcstDay0, fcstDay1, null, null, null
        );
    }

    @Test
    void getWeatherResponse_shouldReturnResponse_whenCityNameProvided() {
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = weatherService.getWeatherResponse("Paris");

        assertNotNull(result);
        assertEquals("Paris", result.cityInfoDto().name());
        assertEquals("FR", result.cityInfoDto().country());
        assertEquals(15, result.currentCondition().tmp());
        assertEquals("Sunny", result.currentCondition().condition());
        assertFalse(result.days().isEmpty());
    }

    @Test
    void getWeatherResponse_shouldReturnAllDaysSorted_whenCityNameProvided() {
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = weatherService.getWeatherResponse("Paris");

        final List<LocalDate> dates = result.days().values().stream()
                .map(DayInfoResponse::date)
                .toList();
        assertEquals(dates, dates.stream().sorted().toList());
    }

    @Test
    void getWeatherResponse_shouldReturnResponse_whenDefaultCityUsed() {
        when(data.getCityName()).thenReturn("Paris");
        when(data.getHowMuchDays()).thenReturn(2);
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = weatherService.getWeatherResponse();

        assertNotNull(result);
        assertEquals("Paris", result.cityInfoDto().name());
    }

    @Test
    void getWeatherResponse_shouldLimitDays_whenHowMuchDaysProvided() {
        when(data.getCityName()).thenReturn("Paris");
        when(data.getHowMuchDays()).thenReturn(1);
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);

        final CityWeatherResponse result = weatherService.getWeatherResponse();

        assertEquals(1, result.days().size());
    }

    @Test
    void getWeatherResponse_shouldThrowNotFoundException_whenCityNameIsNull() {
        when(data.getCityName()).thenThrow(new NotFoundException(ConstantUtils.ERROR_GET_CITY_NAME_EMPTY));

        assertThrows(NotFoundException.class, () -> weatherService.getWeatherResponse());
    }

    @Test
    void getWeatherResponse_shouldThrowNotFoundException_whenHowMuchDaysIsNull() {
        when(data.getCityName()).thenReturn("Paris");
        when(apiWeatherService.getApiData("Paris")).thenReturn(apiResponse);
        when(data.getHowMuchDays()).thenThrow(new NotFoundException(ConstantUtils.ERROR_GET_HOW_MUCH_DAYS_EMPTY));

        assertThrows(NotFoundException.class, () -> weatherService.getWeatherResponse());
    }
}
