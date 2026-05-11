package nextoo.academy.weathersport.repository.custom.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.exception.JoinFailException;
import nextoo.academy.weathersport.repository.custom.CustomLicenceRepository;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import nextoo.academy.weathersport.utils.ConstantUtils;
import org.springframework.util.ObjectUtils;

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
        Join<LicenseeEntity, SportEntity> sportJoin = null;

        if(wrapper.sportName().isPresent() || wrapper.indoor().isPresent() || wrapper.outdoor().isPresent() || wrapper.weatherTypeList().isPresent()) {
            sportJoin = root.join("sport", JoinType.INNER);
            if (ObjectUtils.isEmpty(sportJoin)) {
                throw new JoinFailException(ConstantUtils.ERROR_FAIL_JOIN_SPORT);
            }
        }

        final List<Predicate> predicates = new ArrayList<>();

        if(wrapper.isActive().isPresent()) {
            predicates.add(getActivePredicate(wrapper,cb,root));
        }
        if(wrapper.sportName().isPresent()) {
            predicates.add(cb.equal(sportJoin.get("name"), wrapper.sportName().get()));
        }
        if(wrapper.indoor().isPresent()){
            predicates.add(cb.equal(sportJoin.get("indoor"), wrapper.indoor().get()));
        }
        if(wrapper.outdoor().isPresent()){
            predicates.add(cb.equal(sportJoin.get("outdoor"), wrapper.outdoor().get()));
        }
        if (wrapper.weatherTypeList().isPresent()) {
            final Join<SportEntity, PreferenceEntity> preferenceJoin = sportJoin.join("preferences", JoinType.INNER);
            if (ObjectUtils.isEmpty(preferenceJoin)) {
                throw new JoinFailException(ConstantUtils.ERROR_FAIL_JOIN_PREFERENCES);
            }
            predicates.add(preferenceJoin.get("weatherType").in(wrapper.weatherTypeList().get()));
        }

        query.where(predicates.toArray(new Predicate[0])).distinct(true);
        return entityManager.createQuery(query).getResultList();
    }

    public Predicate getActivePredicate(final LicenceCriteriaWrapper wrapper, final CriteriaBuilder cb, final Root<LicenseeEntity> root) {
        if(wrapper.isActive().get()) {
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
