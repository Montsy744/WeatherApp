package nextoo.academy.weathersport.dto.response;

import lombok.Builder;
import nextoo.academy.weathersport.data.entity.SportEntity;

@Builder
public record SportResponse (
        Integer id,
        String name
) {
    public static SportResponse from(final SportEntity sportEntity) {
        return SportResponse.builder()
                .id(sportEntity.getId())
                .name(sportEntity.getName())
                .build();
    }
}
