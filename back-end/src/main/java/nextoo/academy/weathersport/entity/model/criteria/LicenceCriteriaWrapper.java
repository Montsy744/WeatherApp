package nextoo.academy.weathersport.entity.model.criteria;

import nextoo.academy.weathersport.enumeration.WeatherType;

import java.util.List;
import java.util.Optional;

public record LicenceCriteriaWrapper(
    Optional<Boolean> isActive,
    Optional<String> sportName,
    Optional<Boolean> indoor,
    Optional<Boolean> outdoor,
    Optional<List<WeatherType>> weatherTypeList
) {}
