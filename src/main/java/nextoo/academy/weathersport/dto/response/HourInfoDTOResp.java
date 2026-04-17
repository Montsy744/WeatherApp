package nextoo.academy.weathersport.dto.response;

public record HourInfoDTOResp(
        String condition,
        Integer temperature,
        Integer wind_speed) {
}
