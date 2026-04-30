package nextoo.academy.weathersport.service.database.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.dto.request.LicencePutRequest;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.LicenseRepository;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.exception.FalseArgumentException;
import nextoo.academy.weathersport.exception.ConflictException;
import nextoo.academy.weathersport.exception.NotFoundException;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.service.database.LicenceService;
import nextoo.academy.weathersport.service.database.PersonService;
import nextoo.academy.weathersport.service.database.SportService;
import nextoo.academy.weathersport.utils.ConstantUtils;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.ObjectUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LicenceServiceImpl implements LicenceService {

    private final SportService sportService;
    private final PersonService personService;
    private final LicenseRepository repository;


    @Override
    public List<LicenseResponse> findAll() {
        return repository.findAll().stream().map(LicenseResponse::from).toList();
    }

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

    @Transactional
    public LicenseResponse creat(final LicenceRequest request) {

        final PersonEntity person = personService.findPersonByRequest(request);
        final SportEntity sport = sportService.findSportByRequestOrThrow(request);
        findByIdsOrThrowIfPresent(request, sport, person);

        LicenseeEntity licensee =  LicenseeEntity.from(person, sport, request.startDate(), request.endDate());
        licensee = repository.save(licensee);
        return LicenseResponse.from(licensee);
    }

    @Transactional
    public LicenseResponse update(final Integer idPerson, final Integer idSport, final LicencePutRequest request) {
        final Optional<LicenseeEntity> licensee = repository.findBySportIdAndPersonId(idSport, idPerson);

        if(licensee.isEmpty()) {
            throw new NotFoundException(String.format("Licence non trouvé trouvé pour l'id de persone %s et l'id de sport %s. Utilisez POST pour ajouter une donnée. ",  idPerson, idSport));
        }

        LicenseeEntity licenseeEntity = licensee.get();

        licenseeEntity.setStartDateLicense(request.startDate());
        licenseeEntity.setEndDateLicense(request.endDate());
        licenseeEntity = repository.save(licenseeEntity);
        return LicenseResponse.from(licenseeEntity);
    }

    @Override
    @Transactional
    public void deleteAllLicenceBySport(final SportEntity sportEntity) {
        repository.deleteAllBySportIs(sportEntity);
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

    private void findByIdsOrThrowIfPresent(final LicenceRequest request, final SportEntity sport, final PersonEntity person) {
        final Optional<LicenseeEntity> licence = repository.findBySportIdAndPersonId(sport.getId(), person.getId());

        if(licence.isPresent()) {
            throw new ConflictException(String.format("Licence déjà trouvé pour : %s. Utilisez PUT pour modifier les données. ", request.sportName()));
        }
    }
}
