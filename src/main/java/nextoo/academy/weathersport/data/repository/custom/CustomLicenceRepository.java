package nextoo.academy.weathersport.data.repository.custom;

import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;

import java.util.List;

public interface CustomLicenceRepository {
    List<LicenseeEntity> findAllByCriteria(final LicenceCriteriaWrapper wrapper);
}
