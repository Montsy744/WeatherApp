package nextoo.academy.weathersport.business.services.bo;

public record HourInfoBo(
        String condition,
        Integer temperature,
        Integer windSpeed) {
}
