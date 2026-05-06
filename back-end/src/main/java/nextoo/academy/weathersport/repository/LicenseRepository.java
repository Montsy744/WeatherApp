package nextoo.academy.weathersport.repository;

import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.LicenseeId;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.repository.custom.CustomLicenceRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface LicenseRepository extends JpaRepository<LicenseeEntity, LicenseeId>, CustomLicenceRepository {
    Optional<LicenseeEntity> findBySportIdAndPersonId(final Integer sportId, final Integer personId);
    List<LicenseeEntity> findAllBySportIs(final SportEntity sport);
    void deleteAllBySportIs(final SportEntity sport);
}
