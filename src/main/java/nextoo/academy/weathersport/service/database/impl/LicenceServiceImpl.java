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
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.MultiLicenseesExcpetion;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.service.database.LicenceService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LicenceServiceImpl implements LicenceService {

    private final PersonRepository personRepository;
    private final SportRepository sportRepository;
    private final LicenseRepository licenseRepository;

    @Override
    public List<LicenseResponse> findAllByCriteria(final LicenceCriteriaWrapper wrapper) {
        return licenseRepository.findAllByCriteria(wrapper).stream().map(LicenseResponse::from).toList();
    }

    public LicenseResponse creatLicence(final LicenceRequest request) {

        final PersonEntity person = findPersonByRequest(request);
        final SportEntity sport = findSportByRequest(request);

        if(!ObjectUtils.isEmpty(licenseRepository.findBySportIdAndPersonId(sport.getId(),person.getId()))) {
            throw new MultiLicenseesExcpetion("Licence déjà trouvé pour : " + request.sportName() + ". Utilisez PUT pour modifier les données. ");
        }

        final LicenseeEntity licensee =  LicenseeEntity.create(person, sport, request.startDate(), request.endDate());
        licenseRepository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    public LicenseResponse updateLicence(final LicenceRequest request) {
        final PersonEntity person = findPersonByRequestAndThrow(request);
        final SportEntity sport = findSportByRequest(request);
        final LicenseeEntity licensee = licenseRepository.findBySportIdAndPersonId(sport.getId(), person.getId());

        if(ObjectUtils.isEmpty(licensee)) {
            throw new NotFoundException("Licence non trouvé trouvé pour : " + request.sportName() + ". Utilisez POST pour ajouter une donnée. ");
        } else if(ObjectUtils.isEmpty(request.startDate()) || ObjectUtils.isEmpty(request.endDate())) {
            throw new FalseArgumentException(ConstantUtils.ERROR_TYPE_LICENCE_REQUEST_GIVE);
        }

        licensee.setStartDateLicense(request.startDate());
        licensee.setEndDateLicense(request.endDate());
        licenseRepository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    private PersonEntity findPersonByRequest(final LicenceRequest request) {
        return personRepository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseGet(() -> personRepository.save(PersonEntity.create(request.firstname(), request.lastname())));
    }

    private SportEntity findSportByRequest(final LicenceRequest request) {
        return sportRepository
                .findByName(request.sportName())
                .orElseThrow(() -> new NotFoundException("Sport introuvable : " + request.sportName()));
    }

    private PersonEntity findPersonByRequestAndThrow(final LicenceRequest request) {
        return personRepository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseThrow(() -> new NotFoundException("Person introuvable : " + request.firstname() + " " + request.lastname()));
    }

}
