package nextoo.academy.weathersport.service.database.impl;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonServiceImplTest {
    @Mock private PersonRepository repository;
    @InjectMocks private PersonServiceImpl service;

    private LicenceRequest request;
    private PersonEntity person;

    @BeforeEach
    void setUp() {
        person = PersonEntity.from("Alice", "Dupont");
        request = new LicenceRequest("Alice", "Dupont", "Football",LocalDate.now(), LocalDate.now().plusYears(1));
    }

    @Test
    void findPersonByRequest_shouldReturnPerson() {
        when(repository.findByFirstNameAndLastName(anyString(), anyString())).thenReturn(Optional.of(person));
        assertEquals(person, service.findPersonByRequest(request));
    }

    @Test
    void findPersonByRequest_shouldSaveAndReturnPerson_whenPersonNotFound() {
        when(repository.findByFirstNameAndLastName(anyString(), anyString())).thenReturn(Optional.empty());
        when(repository.save(any(PersonEntity.class))).thenReturn(person);

        service.findPersonByRequest(request);

        verify(repository).save(any(PersonEntity.class));
    }

    @Test
    void findPersonByRequestOrThrow_shouldReturnPerson_whenPersonExists() {
        when(repository.findByFirstNameAndLastName(anyString(), anyString())).thenReturn(Optional.of(person));

        assertEquals(person, service.findPersonByRequestOrThrow(request));
    }

    @Test
    void findPersonByRequestOrThrow_shouldThrowNotFoundException_whenPersonNotFound() {
        when(repository.findByFirstNameAndLastName(anyString(), anyString())).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () ->
                service.findPersonByRequestOrThrow(request)
        );
    }

}
