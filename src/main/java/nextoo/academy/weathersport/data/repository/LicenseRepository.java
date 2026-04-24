package nextoo.academy.weathersport.data.repository;

import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.entity.LicenseeId;
import nextoo.academy.weathersport.data.repository.custom.CustomLicenceRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseRepository extends JpaRepository<LicenseeEntity, LicenseeId>, CustomLicenceRepository {
    LicenseeEntity findBySportIdAndPersonId(Integer sportId, Integer personId);
}
