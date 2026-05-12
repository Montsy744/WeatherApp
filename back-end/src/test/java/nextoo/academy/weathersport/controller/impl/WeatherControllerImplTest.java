package nextoo.academy.weathersport.controller.impl;

import nextoo.academy.weathersport.dto.response.api.weather.CityWeatherResponse;
import nextoo.academy.weathersport.dto.response.api.weather.DayInfoResponse;
import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;
import nextoo.academy.weathersport.service.api.weather.HotDayService;
import nextoo.academy.weathersport.service.api.weather.HumidityService;
import nextoo.academy.weathersport.service.api.weather.RainyDaysService;
import nextoo.academy.weathersport.service.api.weather.WeatherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherControllerImplTest {

    @Mock
    private WeatherService weatherServiceImpl;

    @Mock
    private RainyDaysService rainyDaysServiceImpl;

    @Mock
    private HumidityService humidityServiceImpl;

    @Mock
    private HotDayService hotDayService;

    @InjectMocks
    private WeatherControllerImpl controller;

    private CityWeatherResponse cityWeatherResponse;
    private HumidityResponse humidityResponse;
    private DayInfoResponse dayInfoResponse;

    @BeforeEach
    void setUp() {
        cityWeatherResponse = new CityWeatherResponse(null, null, Map.of());
        humidityResponse = new HumidityResponse(60, Map.of(), null);
        dayInfoResponse = DayInfoResponse.builder()
                .day("Lundi")
                .date(LocalDate.of(2025, 1, 1))
                .temperatureMin(10)
                .temperatureMax(20)
                .condition("Sunny")
                .hours(Map.of())
                .build();
    }


    @Test
    void getDefault_shouldReturnOk_whenDataExists() {
        when(weatherServiceImpl.getWeatherResponse()).thenReturn(cityWeatherResponse);

        final ResponseEntity<CityWeatherResponse> result = controller.getDefault();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(cityWeatherResponse, result.getBody());
    }

    @Test
    void getDefault_shouldReturnNotFound_whenDataIsNull() {
        when(weatherServiceImpl.getWeatherResponse()).thenReturn(null);

        final ResponseEntity<CityWeatherResponse> result = controller.getDefault();

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void getByCityName_shouldReturnOk_whenDataExists() {
        when(weatherServiceImpl.getWeatherResponse("Paris")).thenReturn(cityWeatherResponse);

        final ResponseEntity<CityWeatherResponse> result = controller.getByCityName("Paris");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(cityWeatherResponse, result.getBody());
    }

    @Test
    void getByCityName_shouldReturnNotFound_whenDataIsNull() {
        when(weatherServiceImpl.getWeatherResponse("Paris")).thenReturn(null);

        final ResponseEntity<CityWeatherResponse> result = controller.getByCityName("Paris");

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void getDefaultRainy_shouldReturnOk_whenDataExists() {
        when(rainyDaysServiceImpl.getRainyDays()).thenReturn(cityWeatherResponse);

        final ResponseEntity<CityWeatherResponse> result = controller.getDefaultRainy();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(cityWeatherResponse, result.getBody());
    }

    @Test
    void getDefaultRainy_shouldReturnNotFound_whenDataIsNull() {
        when(rainyDaysServiceImpl.getRainyDays()).thenReturn(null);

        final ResponseEntity<CityWeatherResponse> result = controller.getDefaultRainy();

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }


    @Test
    void getByCityNameRainy_shouldReturnOk_whenDataExists() {
        when(rainyDaysServiceImpl.getRainyDays("Paris")).thenReturn(cityWeatherResponse);

        final ResponseEntity<CityWeatherResponse> result = controller.getByCityNameRainy("Paris");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(cityWeatherResponse, result.getBody());
    }

    @Test
    void getByCityNameRainy_shouldReturnNotFound_whenDataIsNull() {
        when(rainyDaysServiceImpl.getRainyDays("Paris")).thenReturn(null);

        final ResponseEntity<CityWeatherResponse> result = controller.getByCityNameRainy("Paris");

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }


    @Test
    void getDefaultHumidity_shouldReturnOk_whenDataExists() {
        when(humidityServiceImpl.getHumidityStat()).thenReturn(humidityResponse);

        final ResponseEntity<HumidityResponse> result = controller.getDefaultHumidity();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(humidityResponse, result.getBody());
    }

    @Test
    void getDefaultHumidity_shouldReturnNotFound_whenDataIsNull() {
        when(humidityServiceImpl.getHumidityStat()).thenReturn(null);

        final ResponseEntity<HumidityResponse> result = controller.getDefaultHumidity();

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void getByCityNameHumidity_shouldReturnOk_whenDataExists() {
        when(humidityServiceImpl.getHumidityStat("Paris")).thenReturn(humidityResponse);

        final ResponseEntity<HumidityResponse> result = controller.getByCityNameHumidity("Paris");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(humidityResponse, result.getBody());
    }

    @Test
    void getByCityNameHumidity_shouldReturnNotFound_whenDataIsNull() {
        when(humidityServiceImpl.getHumidityStat("Paris")).thenReturn(null);

        final ResponseEntity<HumidityResponse> result = controller.getByCityNameHumidity("Paris");

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void getDefaultHotDay_shouldReturnOk_whenDataExists() {
        when(hotDayService.getMustHotDay()).thenReturn(dayInfoResponse);

        final ResponseEntity<DayInfoResponse> result = controller.getDefaultHotDay();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(dayInfoResponse, result.getBody());
    }

    @Test
    void getDefaultHotDay_shouldReturnNotFound_whenDataIsNull() {
        when(hotDayService.getMustHotDay()).thenReturn(null);

        final ResponseEntity<DayInfoResponse> result = controller.getDefaultHotDay();

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void getByCityNameHotDay_shouldReturnOk_whenDataExists() {
        when(hotDayService.getMustHotDay("Paris")).thenReturn(dayInfoResponse);

        final ResponseEntity<DayInfoResponse> result = controller.getByCityNameHotDay("Paris");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(dayInfoResponse, result.getBody());
    }

    @Test
    void getByCityNameHotDay_shouldReturnNotFound_whenDataIsNull() {
        when(hotDayService.getMustHotDay("Paris")).thenReturn(null);

        final ResponseEntity<DayInfoResponse> result = controller.getByCityNameHotDay("Paris");

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }
}
