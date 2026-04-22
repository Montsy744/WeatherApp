package nextoo.academy.weathersport.data.repository;

import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.entity.LicenseeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseRepository extends JpaRepository<LicenseeEntity, LicenseeId> {
    LicenseeEntity findBySportIdAndPersonId(Integer sportId, Integer personId);
}
