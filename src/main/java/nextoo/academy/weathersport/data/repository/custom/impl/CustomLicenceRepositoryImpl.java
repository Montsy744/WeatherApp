package nextoo.academy.weathersport.data.repository.custom.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.data.entity.LicenseeEntity;
import nextoo.academy.weathersport.data.entity.PreferenceEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.custom.CustomLicenceRepository;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class CustomLicenceRepositoryImpl implements CustomLicenceRepository {

    private final EntityManager entityManager;

    @Override
    public List<LicenseeEntity> findAllByCriteria(final LicenceCriteriaWrapper wrapper) {

        final CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        final CriteriaQuery<LicenseeEntity> query = cb.createQuery(LicenseeEntity.class);
        final Root<LicenseeEntity> root = query.from(LicenseeEntity.class);
        query.select(root);
        Join<LicenseeEntity, SportEntity> sportJoin = root.join("sport", JoinType.INNER);
        Join<SportEntity, PreferenceEntity> preferenceJoin = sportJoin.join("preferences", JoinType.LEFT);

        List<Predicate> predicates = new ArrayList<>();

        predicates.add(getActivePredicate(wrapper,cb,root));
        predicates.add(cb.equal(sportJoin.get("name"), wrapper.sportName()));

        if(wrapper.indoor().isPresent()){
            predicates.add(cb.equal(sportJoin.get("indoor"), wrapper.indoor().get()));
        }
        if(wrapper.outdoor().isPresent()){
            predicates.add(cb.equal(sportJoin.get("outdoor"), wrapper.outdoor().get()));
        }
        if (wrapper.weatherTypeList() != null && !wrapper.weatherTypeList().isEmpty()) {
            predicates.add(preferenceJoin.get("weatherType").in(wrapper.weatherTypeList()));
        }

        query.where(predicates.toArray(new Predicate[]{}));
        log.info("query: {}", query.toString());

        List<LicenseeEntity> result = entityManager.createQuery(query).getResultList();
        log.info(result.toString());
        return result;
    }

    public Predicate getActivePredicate(final LicenceCriteriaWrapper wrapper, final CriteriaBuilder cb, final Root<LicenseeEntity> root) {
        if(wrapper.isActive()) {
            return cb.between(
                    cb.literal(LocalDate.now()),
                    root.get("startDateLicense"),
                    root.get("endDateLicense")
            );
        } else {
            return cb.not(
                    cb.between(
                            cb.literal(LocalDate.now()),
                            root.get("startDateLicense"),
                            root.get("endDateLicense")
                    ));
        }
    }
}
