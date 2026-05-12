package nextoo.academy.weathersport.service.database.impl;

import nextoo.academy.weathersport.dto.request.LicencePutRequest;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.repository.LicenseRepository;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.exception.ConflictException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.database.PersonService;
import nextoo.academy.weathersport.service.database.SportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class LicenceServiceImplTest {


    @Mock private LicenseRepository repository;
    @Mock private SportService sportService;
    @Mock private PersonService personService;
    @InjectMocks private LicenceServiceImpl service;

    private SportEntity sport;
    private PersonEntity person;
    private LicenseeEntity licensee;
    private LicenseResponse licenseResponse;
    private LicenceRequest request;
    private LicencePutRequest requestPut;

    @BeforeEach
    void setUp() {
        sport = SportEntity.from("Football", true, false, new ArrayList<>());
        person = PersonEntity.from("Alice", "Dupont");
        licensee = LicenseeEntity.from(person, sport, LocalDate.now(), LocalDate.now().plusYears(1));
        licenseResponse = LicenseResponse.from(licensee);
        request = new LicenceRequest("Alice", "Dupont", "Football", LocalDate.now(), LocalDate.now().plusYears(1));
        requestPut = new LicencePutRequest(LocalDate.now(), LocalDate.now().plusYears(1));
    }

    @Test
    void findAll_shouldReturnAllLicence() {
        when(repository.findAll()).thenReturn(List.of(licensee));
        assertEquals(List.of(licenseResponse), service.findAll());
    }

    @Test
    void findAllByCriteria_shouldBuildEmptyWrapper_whenAllParamsAreNull() {
        service.findAllByCriteria(null, null, null, null, null);

        verify(repository).findAllByCriteria(new LicenceCriteriaWrapper(
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
        ));
    }

    @Test
    void findAllByCriteria_shouldBuildWrapper_whenAllParamsArePresent() {
        service.findAllByCriteria("true", "Rugby", "true", "false", List.of(WeatherType.SUN));

        verify(repository).findAllByCriteria(new LicenceCriteriaWrapper(
                Optional.of(true), Optional.of("Rugby"), Optional.of(true), Optional.of(false), Optional.of(List.of(WeatherType.SUN))
        ));
    }

    @Test
    void findAllByCriteria_shouldThrow_whenIsActiveIsNotBoolean() {
        assertThatThrownBy(() -> service.findAllByCriteria("maybe", null, null, null, null))
                .isInstanceOf(FalseArgumentException.class);
    }

    @Test
    void creat_shouldCreateLicense_whenPersonDoesNotExist() {
        when(personService.findPersonByRequest(request)).thenReturn(person);
        when(sportService.findSportByRequestOrThrow(request)).thenReturn(sport);
        when(repository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(Optional.empty());
        when(repository.save(any(LicenseeEntity.class))).thenReturn(licensee);

        LicenseResponse response = service.creat(request);

        assertNotNull(response);
        verify(repository).save(any(LicenseeEntity.class));
    }

    @Test
    void creat_shouldReuseExistingPerson_whenPersonAlreadyExists() {
        when(personService.findPersonByRequest(request)).thenReturn(person);
        when(sportService.findSportByRequestOrThrow(request)).thenReturn(sport);
        when(repository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(Optional.empty()); // null -> Optional.empty()
        when(repository.save(any(LicenseeEntity.class))).thenReturn(licensee);

        service.creat(request);

        verify(repository).save(any(LicenseeEntity.class));
    }

    @Test
    void creat_shouldThrow_whenLicenseAlreadyExists() {
        when(personService.findPersonByRequest(request)).thenReturn(person);
        when(sportService.findSportByRequestOrThrow(request)).thenReturn(sport);
        when(repository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(Optional.of(licensee));

        assertThrows(ConflictException.class, () -> service.creat(request));
        verify(repository, never()).save(any());
    }

    @Test
    void update_shouldUpdateLicense_whenLicenseExists() {
        when(repository.findBySportIdAndPersonId(any(), any())).thenReturn(Optional.of(licensee));
        when(repository.save(licensee)).thenReturn(licensee); // ligne manquante

        LicenseResponse response = service.update(person.getId(), sport.getId(), requestPut);

        assertNotNull(response);
        verify(repository).save(licensee);
    }

    @Test
    void update_shouldThrow_whenLicenseNotFound() {
        when(repository.findBySportIdAndPersonId(any(), any())).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.update(10, 10, requestPut));
        verify(repository, never()).save(any());
    }

    @Test
    void deleteAllLicenceBySport_shouldDeleteAll_whenLicensesExist() {
        service.deleteAllLicenceBySport(sport);

        verify(repository).deleteAllBySportIs(sport);
    }
}