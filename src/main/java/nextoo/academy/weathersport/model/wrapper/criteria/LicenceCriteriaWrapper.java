package nextoo.academy.weathersport.wrapper.criteria;

import nextoo.academy.weathersport.bo.WeatherType;

import java.util.List;
import java.util.Optional;

public record LicenceCriteriaWrapper(
    boolean isActive,
    String sportName,
    Optional<Boolean> indoor,
    Optional<Boolean> outdoor,
    List<WeatherType> weatherTypeList
) {}
