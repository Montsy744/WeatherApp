package nextoo.academy.weathersport.service.database.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.dto.request.LicencePutRequest;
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
import nextoo.academy.weathersport.service.database.PersonService;
import nextoo.academy.weathersport.service.database.SportService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LicenceServiceImpl implements LicenceService {

    private final SportService sportService;
    private final PersonService personService;
    private final LicenseRepository repository;

    @Override
    public List<LicenseResponse> findAllByCriteria(final String isActive, final String sportName, final String indoor, final String outdoor, final List<WeatherType> weatherTypeList) {
        final LicenceCriteriaWrapper wrapper = new LicenceCriteriaWrapper(
                ObjectUtils.isEmpty(isActive) ? Optional.empty() : Optional.of(getBoolean(isActive)),
                ObjectUtils.isEmpty(sportName) ? Optional.empty() : Optional.of(sportName),
                ObjectUtils.isEmpty(indoor) ? Optional.empty() : Optional.of(getBoolean(indoor)),
                ObjectUtils.isEmpty(outdoor) ? Optional.empty() : Optional.of(getBoolean(outdoor)),
                ObjectUtils.isEmpty(weatherTypeList) ? Optional.empty() : Optional.of(weatherTypeList)
        );


        return repository.findAllByCriteria(wrapper).stream().map(LicenseResponse::from).toList();
    }

    public LicenseResponse creat(final LicenceRequest request) {

        final PersonEntity person = personService.findPersonByRequest(request);
        final SportEntity sport = sportService.findSportByRequestOrThrow(request);

        if(!ObjectUtils.isEmpty(repository.findBySportIdAndPersonId(sport.getId(),person.getId()))) {
            throw new MultiLicenseesExcpetion(String.format("Licence déjà trouvé pour : %s. Utilisez PUT pour modifier les données. ", request.sportName()));
        }

        final LicenseeEntity licensee =  LicenseeEntity.create(person, sport, request.startDate(), request.endDate());
        repository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    public LicenseResponse update(final Integer idPerson, final Integer idSport, final LicencePutRequest request) {
        final LicenseeEntity licensee = repository.findBySportIdAndPersonId(idSport, idPerson);

        if(ObjectUtils.isEmpty(licensee)) {
            throw new NotFoundException(String.format("Licence non trouvé trouvé pour l'id de persone %s et l'id de sport %s. Utilisez POST pour ajouter une donnée. ",  idPerson, idSport));
        } else if(ObjectUtils.isEmpty(request.startDate()) || ObjectUtils.isEmpty(request.endDate())) {
            throw new FalseArgumentException(ConstantUtils.ERROR_TYPE_LICENCE_REQUEST_GIVE);
        }

        licensee.setStartDateLicense(request.startDate());
        licensee.setEndDateLicense(request.endDate());
        repository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    @Override
    public void deleteAllLicenceBySport(final SportEntity sportEntity) {
        repository.deleteAll(
                repository.findAllBySportIs(sportEntity)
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



}
