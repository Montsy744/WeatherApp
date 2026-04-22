package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.bo.WeatherType;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class SportServiceImplTest {

    @Mock private SportRepository repository;
    @InjectMocks private SportServiceImpl sportService;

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
}