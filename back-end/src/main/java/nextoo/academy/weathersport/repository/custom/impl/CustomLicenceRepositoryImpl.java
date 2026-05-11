package nextoo.academy.weathersport.repository.custom.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.repository.custom.CustomLicenceRepository;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;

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

        final List<Predicate> predicates = new ArrayList<>();

        wrapper.isActive().ifPresent(activeLicence -> predicates.add(getActivePredicate(cb, root, activeLicence)));

        addSportPredicates(wrapper, cb, root, predicates);

        query.where(predicates.toArray(Predicate[]::new)).distinct(true);
        return entityManager.createQuery(query).getResultList();
    }

    private void addSportPredicates(final LicenceCriteriaWrapper wrapper,
                                    final CriteriaBuilder cb,
                                    final Root<LicenseeEntity> root,
                                    final List<Predicate> predicates) {

        if (wrapper.sportName().isEmpty() && wrapper.indoor().isEmpty()
                && wrapper.outdoor().isEmpty() && wrapper.weatherTypeList().isEmpty()) {
            return;
        }

        final Join<LicenseeEntity, SportEntity> sportJoin = root.join("sport", JoinType.INNER);

        wrapper.sportName().ifPresent(name ->
                predicates.add(cb.equal(sportJoin.get("name"), name))
        );

        wrapper.indoor().ifPresent(indoor ->
                predicates.add(cb.equal(sportJoin.get("indoor"), indoor))
        );

        wrapper.outdoor().ifPresent(outdoor ->
                predicates.add(cb.equal(sportJoin.get("outdoor"), outdoor))
        );

        wrapper.weatherTypeList().ifPresent(weatherList -> addWeatherTypePredicates(weatherList, sportJoin, predicates));
    }

    private void addWeatherTypePredicates(final List<WeatherType> weathers,
                                          final Join<LicenseeEntity, SportEntity> sportJoin,
                                          final List<Predicate> predicates) {

        final Join<SportEntity, PreferenceEntity> preferenceJoin = sportJoin.join("preferences", JoinType.INNER);
        predicates.add(preferenceJoin.get("weatherType").in(weathers));
    }

    public Predicate getActivePredicate(final CriteriaBuilder cb, final Root<LicenseeEntity> root, boolean isActive) {
        if(isActive) {
            return cb.between(
                    cb.literal(LocalDate.now()),
                    root.get("startDateLicense"),
                    root.get("endDateLicense")
            );
        }
        return cb.not(
                cb.between(
                        cb.literal(LocalDate.now()),
                        root.get("startDateLicense"),
                        root.get("endDateLicense")
                ));

    }
}
