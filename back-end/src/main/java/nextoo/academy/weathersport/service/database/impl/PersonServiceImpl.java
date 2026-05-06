package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.repository.PersonRepository;
import nextoo.academy.weathersport.service.database.PersonService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository repository;

    public PersonEntity findPersonByRequest(final LicenceRequest request) {
        return repository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseGet(() -> repository.save(PersonEntity.from(request.firstname(), request.lastname())));
    }


    public PersonEntity findPersonByRequestOrThrow(final LicenceRequest request) {
        return repository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseThrow(() -> new NotFoundException(String.format("Person introuvable : %s %s", request.firstname(), request.lastname())));
    }
}
