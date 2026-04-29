package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.LicenseRepository;
import nextoo.academy.weathersport.repository.PersonRepository;
import nextoo.academy.weathersport.repository.SportRepository;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.MultiLicenseesExcpetion;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.service.database.LicenceService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class LicenceServiceImpl implements LicenceService {

    private final PersonRepository personRepository;
    private final SportRepository sportRepository;
    private final LicenseRepository licenseRepository;

    @Override
    public List<LicenseResponse> findAllByCriteria(final String isActive, final String sportName, final String indoor, final String outdoor, final List<WeatherType> weatherTypeList) {
        final LicenceCriteriaWrapper wrapper = new LicenceCriteriaWrapper(
                ObjectUtils.isEmpty(isActive) ? Optional.empty() : Optional.of(getBoolean(isActive)),
                ObjectUtils.isEmpty(sportName) ? Optional.empty() : Optional.of(sportName),
                ObjectUtils.isEmpty(indoor) ? Optional.empty() : Optional.of(getBoolean(indoor)),
                ObjectUtils.isEmpty(outdoor) ? Optional.empty() : Optional.of(getBoolean(outdoor)),
                ObjectUtils.isEmpty(weatherTypeList) ? Optional.empty() : Optional.of(weatherTypeList)
        );

        log.info("wrapper: {}", wrapper);

        return licenseRepository.findAllByCriteria(wrapper).stream().map(LicenseResponse::from).toList();
    }

    public LicenseResponse creatLicence(final LicenceRequest request) {

        final PersonEntity person = findPersonByRequest(request);
        final SportEntity sport = findSportByRequestOrThrow(request);

        if(!ObjectUtils.isEmpty(licenseRepository.findBySportIdAndPersonId(sport.getId(),person.getId()))) {
            throw new MultiLicenseesExcpetion("Licence déjà trouvé pour : " + request.sportName() + ". Utilisez PUT pour modifier les données. ");
        }

        final LicenseeEntity licensee =  LicenseeEntity.create(person, sport, request.startDate(), request.endDate());
        licenseRepository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    public LicenseResponse updateLicence(final LicenceRequest request) {
        final PersonEntity person = findPersonByRequestOrThrow(request);
        final SportEntity sport = findSportByRequestOrThrow(request);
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

    @Override
    public void deleteAllLicenceBySport(final SportEntity sportEntity) {
        licenseRepository.deleteAll(
                licenseRepository.findAllBySportIs(sportEntity)
        );
    }

    private boolean getBoolean(final String value) {
        if (value.equals("true")) {
            return true;
        } else if (value.equals("false")) {
            return false;
        } else {
            throw new FalseArgumentException(ConstantUtils.ERROR_NOT_BOOLEAN);
        }
    }

    private PersonEntity findPersonByRequest(final LicenceRequest request) {
        return personRepository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseGet(() -> personRepository.save(PersonEntity.create(request.firstname(), request.lastname())));
    }

    private SportEntity findSportByRequestOrThrow(final LicenceRequest request) {
        return sportRepository
                .findByName(request.sportName())
                .orElseThrow(() -> new NotFoundException("Sport introuvable : " + request.sportName()));
    }

    private PersonEntity findPersonByRequestOrThrow(final LicenceRequest request) {
        return personRepository
                .findByFirstNameAndLastName(request.firstname(), request.lastname())
                .orElseThrow(() -> new NotFoundException("Person introuvable : " + request.firstname() + " " + request.lastname()));
    }

}
