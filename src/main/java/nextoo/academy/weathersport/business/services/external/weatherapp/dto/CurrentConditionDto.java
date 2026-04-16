package nextoo.academy.weathersport.business.services.external.weatherapp.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record CurrentConditionDto(LocalDate date,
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
