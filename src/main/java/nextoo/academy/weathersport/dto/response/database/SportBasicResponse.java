package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.data.entity.SportEntity;

@Builder
public record SportBasicResponse(
        Integer id,
        String name
) {
    public static SportBasicResponse from(final SportEntity sportEntity) {
        return SportBasicResponse.builder()
                .id(sportEntity.getId())
                .name(sportEntity.getName())
                .build();
    }
}
