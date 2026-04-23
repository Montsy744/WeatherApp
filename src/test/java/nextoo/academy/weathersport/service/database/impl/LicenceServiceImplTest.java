package nextoo.academy.weathersport.service.database.impl;

import nextoo.academy.weathersport.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.entity.PersonEntity;
import nextoo.academy.weathersport.data.entity.PreferenceEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.LicenseRepository;
import nextoo.academy.weathersport.data.repository.PersonRepository;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.exception.MultiLicenseesExcpetion;
import nextoo.academy.weathersport.exception.NotFoundException;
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

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class LicenceServiceImplTest {

    @Mock private PersonRepository personRepository;
    @Mock private SportRepository sportRepository;
    @Mock private LicenseRepository licenseRepository;
    @InjectMocks private LicenceServiceImpl licenceService;

    private LicenceRequest request;
    private PersonEntity person;
    private SportEntity sport;
    private LicenseeEntity licensee;

    @BeforeEach
    void setUp() {
        request = new LicenceRequest("Alice", "Dupont", "Football",
                LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31));

        person = PersonEntity.create("Alice", "Dupont");
        sport  = SportEntity.create("Football", true, true, new ArrayList<>());
        licensee = LicenseeEntity.create(person, sport, request.startDate(), request.endDate());
    }

    @Test
    void createLicence_shouldCreateAndReturnLicense_whenPersonDoesNotExist() {

        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.empty());
        when(personRepository.save(any(PersonEntity.class))).thenReturn(person);
        when(sportRepository.findByName("Football")).thenReturn(Optional.of(sport));
        when(licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(null);
        when(licenseRepository.save(any(LicenseeEntity.class))).thenReturn(licensee);

        LicenseResponse response = licenceService.creatLicence(request);

        assertNotNull(response);
        verify(personRepository).save(any(PersonEntity.class));
        verify(licenseRepository).save(any(LicenseeEntity.class));
    }

    @Test
    void createLicence_shouldReuseExistingPerson_whenPersonAlreadyExists() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.of((person)));
        when(sportRepository.findByName("Football")).thenReturn(Optional.of(sport));
        when(licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(null);
        when(licenseRepository.save(any(LicenseeEntity.class))).thenReturn(licensee);

        licenceService.creatLicence(request);

        verify(personRepository, never()).save(any());
    }

    @Test
    void createLicence_shouldThrowMultiLicenseesException_whenLicenseAlreadyExists() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.of(person));
        when(sportRepository.findByName("Football")).thenReturn(Optional.of(sport));
        when(licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(licensee);

        assertThrows(MultiLicenseesExcpetion.class, () -> {
           licenceService.creatLicence(request);
        });
    }

    @Test
    void updateLicence_shouldUpdateAndReturnLicense_whenPersonAlreadyExist() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.of(person));
        when(sportRepository.findByName("Football")).thenReturn(Optional.of(sport));
        when(licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(licensee);

        licenceService.updateLicence(request);

        verify(licenseRepository).save(any(LicenseeEntity.class));
    }

    @Test
    void updateLicence_shouldThrowNotFoundException_whenLicenceNotExist() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.of(person));
        when(sportRepository.findByName("Football")).thenReturn(Optional.of(sport));
        when(licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId())).thenReturn(null);

        assertThrows(NotFoundException.class, () -> {
            licenceService.updateLicence(request);
        });
    }

    @Test
    void updateLicence_shouldThrowNotFoundException_whenPersonNotExist() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> {
            licenceService.updateLicence(request);
        });
    }

    @Test
    void updateLicence_shouldThrowNotFoundException_whenSportNotExist() {
        when(personRepository.findByFirstNameAndLastName("Alice", "Dupont")).thenReturn(Optional.of(person));
        when(sportRepository.findByName("Football")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> {
            licenceService.updateLicence(request);
        });
    }
}