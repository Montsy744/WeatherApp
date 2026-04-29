package nextoo.academy.weathersport.data.repository.custom.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.entity.model.criteria.LicenceCriteriaWrapper;
import nextoo.academy.weathersport.repository.custom.impl.CustomLicenceRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomLicenceRepositoryImplTest {

    @Mock private EntityManager entityManager;
    @Mock private CriteriaBuilder cb;
    @Mock private CriteriaQuery<LicenseeEntity> query;
    @Mock private Root<LicenseeEntity> root;
    @Mock private Predicate predicate;
    @Mock private TypedQuery<LicenseeEntity> typedQuery;
    @Mock private Expression<LocalDate> localDateExpression;
    @Mock private Join<LicenseeEntity, SportEntity> sportJoin;
    @Mock private Join<SportEntity, PreferenceEntity> preferenceJoin;

    private LicenceCriteriaWrapper wrapper;

    @InjectMocks private CustomLicenceRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        when(entityManager.getCriteriaBuilder()).thenReturn(cb);
        when(cb.createQuery(LicenseeEntity.class)).thenReturn(query);
        when(query.from(LicenseeEntity.class)).thenReturn(root);
        when(query.select(root)).thenReturn(query);
        when(entityManager.createQuery(query)).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(List.of());
        when(root.<LicenseeEntity, SportEntity>join("sport", JoinType.INNER)).thenReturn(sportJoin);
        when(sportJoin.<SportEntity, PreferenceEntity>join("preferences", JoinType.LEFT)).thenReturn(preferenceJoin);
    }

    @Test
    void findAllByCriteria_shouldAddBetweenPredicate_whenIsActiveTrue() {
        when(cb.literal(any(LocalDate.class))).thenReturn(localDateExpression);
        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(predicate);

        wrapper = new LicenceCriteriaWrapper(
                Optional.of(true),
                Optional.of("Rugby"),
                Optional.empty(),
                Optional.empty(),
                Optional.of(List.of(WeatherType.values()))
        );
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        Predicate inPredicate = mock();
        when(weatherTypePath.in(wrapper.weatherTypeList().get())).thenReturn(inPredicate);

        repository.findAllByCriteria(wrapper);

        verify(cb).between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        );
        verify(cb, never()).not(any());
    }

    @Test
    void findAllByCriteria_shouldAddNotBetweenPredicate_whenIsActiveFalse() {

        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(predicate);
        when(cb.not(predicate)).thenReturn(predicate);

        wrapper = new LicenceCriteriaWrapper(
                Optional.of(false),
                Optional.of("Rugby"),
                Optional.empty(),
                Optional.empty(),
                Optional.of(List.of(WeatherType.values()))
        );
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        Predicate inPredicate = mock();
        when(weatherTypePath.in(wrapper.weatherTypeList().get())).thenReturn(inPredicate);

        repository.findAllByCriteria(wrapper);

        verify(cb).between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        );
        verify(cb).not(predicate);
    }

    @Test
    void findAllByCriteria_shouldAddWithName() {

        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(predicate);
        when(cb.not(predicate)).thenReturn(predicate);

        Path<String> namePath = mock();
        doReturn(namePath).when(sportJoin).get("name");

        wrapper = new LicenceCriteriaWrapper(
                Optional.of(false),
                Optional.of("Rugby"),
                Optional.empty(),
                Optional.empty(),
                Optional.of(List.of(WeatherType.values()))
        );
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        Predicate inPredicate = mock();
        when(weatherTypePath.in(wrapper.weatherTypeList().get())).thenReturn(inPredicate);

        repository.findAllByCriteria(wrapper);
        verify(cb).equal(namePath, "Rugby");
    }

    @Test
    void findAllByCriteria_shouldAddIndoor_whenIndoorIsPresent() {

        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(predicate);
        when(cb.not(predicate)).thenReturn(predicate);
        Path<String> namePath = mock();
        doReturn(namePath).when(sportJoin).get("name");
        Path<Boolean> indoorPath = mock();
        doReturn(indoorPath).when(sportJoin).get("indoor");

        wrapper = new LicenceCriteriaWrapper(
                Optional.of(false),
                Optional.of("Rugby"),
                Optional.of(true),
                Optional.empty(),
                Optional.of(List.of(WeatherType.values()))
        );
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        Predicate inPredicate = mock();
        when(weatherTypePath.in(wrapper.weatherTypeList().get())).thenReturn(inPredicate);

        repository.findAllByCriteria(wrapper);
        verify(cb).equal(indoorPath, true);
    }

    @Test
    void findAllByCriteria_shouldAddOutdoor_whenOutdoorIsPresent() {

        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(predicate);
        when(cb.not(predicate)).thenReturn(predicate);
        Path<String> namePath = mock();
        doReturn(namePath).when(sportJoin).get("name");
        Path<Boolean> outdoorPath = mock();
        doReturn(outdoorPath).when(sportJoin).get("outdoor");

        wrapper = new LicenceCriteriaWrapper(
                Optional.of(false),
                Optional.of("Rugby"),
                Optional.empty(),
                Optional.of(true),
                Optional.of(List.of(WeatherType.values()))
        );
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        Predicate inPredicate = mock();
        when(weatherTypePath.in(wrapper.weatherTypeList().get())).thenReturn(inPredicate);

        when(preferenceJoin.on(inPredicate)).thenReturn(preferenceJoin);

        repository.findAllByCriteria(wrapper);
        verify(cb).equal(outdoorPath, true);
    }

}