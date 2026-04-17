package nextoo.academy.weathersport.business.rest.previsionmeteo.dto;

import java.time.LocalTime;

public record CurrentConditionDTO(String date,
                                  LocalTime hour,
                                  Integer tmp,
                                  Integer wnd_spd,
                                  Integer wnd_gust,
                                  String wnd_dir,
                                  Double pressure,
                                  Integer humidity,
                                  String condition,
                                  String condition_key,
                                  String icon,
                                  String icon_big) {
}
