package nextoo.academy.weathersport.controller.impl;

import nextoo.academy.weathersport.controller.definition.WeatherByCity;
import nextoo.academy.weathersport.controller.dto.response.CityInfoRespDTO;
import org.springframework.http.ResponseEntity;



public class WeatherByCityImpl implements WeatherByCity {

    @Override
    public ResponseEntity<CityInfoRespDTO> getCityInfo(String cityname) {
        return null;
    }
}
