package nextoo.academy.weathersport.repository.custom;

import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;

import java.util.List;

public interface CustomLicenceRepository {
    List<LicenseeEntity> findAllByCriteria(final LicenceCriteriaWrapper wrapper);
}
