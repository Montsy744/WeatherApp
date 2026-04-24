package nextoo.academy.weathersport.repository;

import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.LicenseeId;
import nextoo.academy.weathersport.repository.custom.CustomLicenceRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseRepository extends JpaRepository<LicenseeEntity, LicenseeId>, CustomLicenceRepository {
    LicenseeEntity findBySportIdAndPersonId(Integer sportId, Integer personId);
}
