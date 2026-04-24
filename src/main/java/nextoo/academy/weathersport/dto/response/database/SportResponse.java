package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.model.bo.InOutdoorType;
import nextoo.academy.weathersport.model.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.PreferenceEntity;
import nextoo.academy.weathersport.data.entity.SportEntity;

import java.util.List;

@Builder
public record SportResponse(
        Integer id,
        String name,
        InOutdoorType where,
        List<WeatherType> preferences
) {
    public static SportResponse from(final SportEntity sportEntity) {
        return SportResponse.builder()
                .id(sportEntity.getId())
                .name(sportEntity.getName())
                .where(sportEntity.isIndoor()? (sportEntity.isOutdoor()? InOutdoorType.EVERYWHERE : InOutdoorType.INDOOR): InOutdoorType.OUTDOOR )
                .preferences(sportEntity.getPreferences().stream().map(PreferenceEntity::getWeatherType).toList())
                .build();
    }
}
