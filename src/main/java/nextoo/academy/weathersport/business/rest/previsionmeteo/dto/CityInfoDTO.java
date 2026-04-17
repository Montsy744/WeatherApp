package nextoo.academy.weathersport.business.rest.previsionmeteo.dto;

public record CityInfoDTO(String name,
                          String country,
                          String latitude,
                          String longitude,
                          String elevation,
                          String sunrise,
                          String sunset) {}
