package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.entity.PersonEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.LicenseRepository;
import nextoo.academy.weathersport.data.repository.PersonRepository;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.exception.MultiLicenseesExcpetion;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.database.LicenceService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
@RequiredArgsConstructor
public class LicenceServiceImpl implements LicenceService {

    private final PersonRepository personRepository;
    private final SportRepository sportRepository;
    private final LicenseRepository licenseRepository;

    public LicenseResponse creatLicence(final LicenceRequest request) {

        final PersonEntity person = personRepository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseGet(() -> personRepository.save(PersonEntity.create(request.firstname(), request.lastname())));

        final SportEntity sport = sportRepository
                .findByName(request.sportName())
                .orElseThrow(() -> new NotFoundException("Sport introuvable : " + request.sportName()));


        if(!ObjectUtils.isEmpty(licenseRepository.findBySportIdAndPersonId(sport.getId(),person.getId()))) {
            throw new MultiLicenseesExcpetion("Licence déjà trouvé pour : " + request.sportName());
        }

        LicenseeEntity licensee =  LicenseeEntity.create(person, sport, request.startDate(), request.endDate());
        licenseRepository.save(licensee);
        return LicenseResponse.from(licensee);
    }

}
