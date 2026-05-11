package nextoo.academy.weathersport.service.api.weather;


import nextoo.academy.weathersport.dto.response.api.weather.HumidityResponse;

public interface HumidityService {
    HumidityResponse getHumidityStat(final String cityName);
    HumidityResponse getHumidityStat();
}
