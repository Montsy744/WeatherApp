package nextoo.academy.weathersport.service.database.impl;


import nextoo.academy.weathersport.model.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.PreferenceEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class SportServiceImplTest {

    @Mock private SportRepository repository;
    @InjectMocks private SportServiceImpl sportService;

    private SportRequest request;
    private SportEntity sport;
    private PreferenceEntity preferenceEntity;


    @BeforeEach
    void setUp() {
        final List<WeatherType> preferences = new ArrayList<>(List.of(WeatherType.values()));
        request = new SportRequest("Rugby", false, true, preferences);
        sport  = SportEntity.create("Rugby", false, true, new ArrayList<>());
        sport.setId(2);
        preferenceEntity = PreferenceEntity.create(sport, WeatherType.SUN);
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
    void creatSport_shouldCreateAndReturnSport() {
        sportService.createSport(request);
        verify(repository).save(any(SportEntity.class));
    }

    @Test
    void deleteSport_shouldDeleteSport_whenSportExists() {
        when(repository.findByName("Rugby")).thenReturn(Optional.of(sport));

        SportResponse result = sportService.deleteSport("Rugby");

        verify(repository).deleteById(sport.getId());
        assertThat(result.name()).isEqualTo("Rugby");
    }

    @Test
    void deleteSport_shouldThrow_NotFoundException_whenSportDoesNotExist() {
        when(repository.findByName("Rugby")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> sportService.deleteSport("Rugby"));

        verify(repository, never()).deleteById(anyInt());
    }
}