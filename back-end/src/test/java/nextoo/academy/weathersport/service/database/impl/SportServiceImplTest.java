package nextoo.academy.weathersport.service.database.impl;


import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.database.LicenceService;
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

    @Mock private LicenceService licenseService;
    @Mock private SportRepository repository;
    @InjectMocks private SportServiceImpl sportService;

    private SportRequest request;
    private SportEntity sport;
    private PreferenceEntity preferenceEntity;


    @BeforeEach
    void setUp() {
        final List<WeatherType> preferences = new ArrayList<>(List.of(WeatherType.values()));
        request = new SportRequest("Rugby", false, true, preferences);
        sport  = SportEntity.from("Rugby", false, true, new ArrayList<>());
        sport.setId(2);
        preferenceEntity = PreferenceEntity.from(sport, WeatherType.SUN);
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
        sportService.create(request);
        verify(repository).save(any(SportEntity.class));
    }

    @Test
    void deleteSport_shouldDeleteSport_whenExists() {
        when(repository.findById(any(Integer.class))).thenReturn(Optional.of(sport));

        sportService.delete(sport.getId());

        verify(licenseService).deleteAllLicenceBySport(sport);
        verify(repository).deleteById(sport.getId());
    }

    @Test
    void deleteSport_shouldThrow_NotFoundException_whenDoesNotExist() {
        when(repository.findById(any(Integer.class))).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> sportService.delete(2));

        verify(repository, never()).deleteById(anyInt());
    }
}