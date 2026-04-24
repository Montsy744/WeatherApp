package nextoo.academy.weathersport.data.repository.custom.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.repository.custom.CustomLicenceRepository;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class CustomLicenceRepositoryImpl implements CustomLicenceRepository {

    private final EntityManager entityManager;

    @Override
    public List<LicenseeEntity> findAllByCriteria(final LicenceCriteriaWrapper wrapper) {

        final CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        final CriteriaQuery<LicenseeEntity> query = cb.createQuery(LicenseeEntity.class);
        final Root<LicenseeEntity> root = query.from(LicenseeEntity.class);
        query.select(root);

        List<Predicate> predicates = new ArrayList<>();
        if (wrapper.isActive()) {
            predicates.add(
                    cb.between(
                            cb.literal(LocalDate.now()),
                            root.get("startDateLicense"),
                            root.get("endDateLicense")
                    )
            );
        } else {
            predicates.add(
                    cb.not(
                        cb.between(
                            cb.literal(LocalDate.now()),
                            root.get("startDateLicense"),
                            root.get("endDateLicense")
                    )));
        }

        query.where(predicates.toArray(new Predicate[]{}));

        return List.of();
    }
}
