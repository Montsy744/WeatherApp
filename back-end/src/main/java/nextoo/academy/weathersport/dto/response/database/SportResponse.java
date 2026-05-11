package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.enumeration.InOutdoorType;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.entity.PreferenceEntity;
import nextoo.academy.weathersport.entity.SportEntity;

import java.util.List;

@Builder
public record SportResponse(
        Integer id,
        String name,
        InOutdoorType where,
        List<WeatherType> preferences
) {
    public static SportResponse from(final SportEntity sportEntity) {
        InOutdoorType type;
        if (sportEntity.isIndoor()) {
            if (sportEntity.isOutdoor()) {
                type = InOutdoorType.EVERYWHERE;
            } else  {
                type = InOutdoorType.INDOOR;
            }
        } else {
            type = InOutdoorType.OUTDOOR;
        }

        return SportResponse.builder()
                .id(sportEntity.getId())
                .name(sportEntity.getName())
                .where(type)
                .preferences(sportEntity.getPreferences().stream().map(PreferenceEntity::getWeatherType).toList())
                .build();
    }
}
