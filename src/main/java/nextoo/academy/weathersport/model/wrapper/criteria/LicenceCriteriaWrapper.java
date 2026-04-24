package nextoo.academy.weathersport.model.wrapper.criteria;

import nextoo.academy.weathersport.model.bo.WeatherType;

import java.util.List;
import java.util.Optional;

public record LicenceCriteriaWrapper(
    boolean isActive,
    String sportName,
    Optional<Boolean> indoor,
    Optional<Boolean> outdoor,
    List<WeatherType> weatherTypeList
) {}
