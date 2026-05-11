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

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomLicenceRepositoryImplTest {

    @Mock private EntityManager entityManager;
    @Mock private CriteriaBuilder cb;
    @Mock private CriteriaQuery<LicenseeEntity> query;
    @Mock private Root<LicenseeEntity> root;
    @Mock private TypedQuery<LicenseeEntity> typedQuery;
    @Mock private Join<LicenseeEntity, SportEntity> sportJoin;
    @Mock private Join<SportEntity, PreferenceEntity> preferenceJoin;

    @InjectMocks private CustomLicenceRepositoryImpl repository;

    private static final String SPORT_NAME = "Rugby";
    private static final LicenseeEntity LICENSEE = mock(LicenseeEntity.class);

    @BeforeEach
    void setUp() {
        when(entityManager.getCriteriaBuilder()).thenReturn(cb);
        when(cb.createQuery(LicenseeEntity.class)).thenReturn(query);
        when(query.from(LicenseeEntity.class)).thenReturn(root);
        when(query.select(root)).thenReturn(query);
        when(query.where(any(Predicate[].class))).thenReturn(query);
        when(query.distinct(true)).thenReturn(query);
        when(entityManager.createQuery(query)).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(List.of(LICENSEE));
    }

    private Predicate mockBetweenPredicate() {
        Predicate between = mock(Predicate.class);
        when(cb.between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        )).thenReturn(between);
        return between;
    }

    private void mockWeatherTypePredicate(final List<WeatherType> weatherTypes) {
        doReturn(preferenceJoin).when(sportJoin).join("preferences", JoinType.INNER);
        Path<Object> weatherTypePath = mock();
        doReturn(weatherTypePath).when(preferenceJoin).get("weatherType");
        when(weatherTypePath.in(weatherTypes)).thenReturn(mock(Predicate.class));
    }

    private LicenceCriteriaWrapper baseWrapper(
            final Optional<Boolean> isActive,
            final Optional<String> sportName,
            final Optional<Boolean> indoor,
            final Optional<Boolean> outdoor,
            final Optional<List<WeatherType>> weatherTypes
    ) {
        return new LicenceCriteriaWrapper(isActive, sportName, indoor, outdoor, weatherTypes);
    }

    @Test
    void findAllByCriteria_shouldReturnResults_whenIsActiveTrue() {
        mockBetweenPredicate();

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.of(true), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(cb).between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        );
        verify(cb, never()).not(any());
    }

    @Test
    void findAllByCriteria_shouldNegateBetwee_whenIsActiveFalse() {
        Predicate between = mockBetweenPredicate();
        when(cb.not(between)).thenReturn(mock(Predicate.class));

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.of(false), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(cb).between(
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any(),
                ArgumentMatchers.<Expression<LocalDate>>any()
        );
        verify(cb).not(between);
    }

    @Test
    void findAllByCriteria_shouldFilterBySportName_whenSportNameIsPresent() {
        Path<String> namePath = mock();
        doReturn(sportJoin).when(root).join("sport", JoinType.INNER);
        doReturn(namePath).when(sportJoin).get("name");

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.empty(), Optional.of(SPORT_NAME), Optional.empty(), Optional.empty(), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(cb).equal(namePath, SPORT_NAME);
    }

    @Test
    void findAllByCriteria_shouldFilterByIndoor_whenIndoorIsPresent() {
        doReturn(sportJoin).when(root).join("sport", JoinType.INNER);
        Path<Boolean> indoorPath = mock();
        doReturn(indoorPath).when(sportJoin).get("indoor");

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.empty(), Optional.empty(), Optional.of(true), Optional.empty(), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(cb).equal(indoorPath, true);
    }

    @Test
    void findAllByCriteria_shouldFilterByOutdoor_whenOutdoorIsPresent() {
        Path<Boolean> outdoorPath = mock();
        doReturn(sportJoin).when(root).join("sport", JoinType.INNER);
        doReturn(outdoorPath).when(sportJoin).get("outdoor");

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(true), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(cb).equal(outdoorPath, true);
    }

    @Test
    void findAllByCriteria_shouldFilterByWeatherType_whenWeatherTypeListIsPresent() {

        doReturn(sportJoin).when(root).join("sport", JoinType.INNER);
        final List<WeatherType> weatherTypes = List.of(WeatherType.SUN, WeatherType.RAIN);
        mockWeatherTypePredicate(weatherTypes);

        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(weatherTypes)
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).containsExactly(LICENSEE);
        verify(preferenceJoin).get("weatherType");
    }

    @Test
    void findAllByCriteria_shouldReturnEmpty_whenNoResultsFound() {
        when(typedQuery.getResultList()).thenReturn(List.of());
        final LicenceCriteriaWrapper wrapper = baseWrapper(
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
        );

        final List<LicenseeEntity> result = repository.findAllByCriteria(wrapper);

        assertThat(result).isEmpty();
    }
}