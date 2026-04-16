package nextoo.academy.weathersport.business.services.external.weatherapp.dto;

import java.time.LocalTime;

public record CityInfoDTO(String name,
                          String country,
                          String latitude,
                          String longitude,
                          String elevation,
                          String sunrise,
                          String sunset) {}
