package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.data.entity.SportEntity;

import java.util.List;

@Builder
public record SportInfoHourResponse(
        String hour,
        List<SportResponse> allSportPossible
) {
    public static SportInfoHourResponse from(final String hour, final List<SportEntity> sportEntity) {
        return SportInfoHourResponse.builder()
                .hour(hour)
                .allSportPossible(sportEntity.stream().map(SportResponse::from).toList())
                .build();
    }
}
