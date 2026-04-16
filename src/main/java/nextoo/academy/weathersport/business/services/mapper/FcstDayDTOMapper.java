package nextoo.academy.weathersport.business.services.mapper;

import nextoo.academy.weathersport.business.services.bo.DayInfoBO;
import nextoo.academy.weathersport.business.services.bo.HourInfoBo;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.FcstDayDTO;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.HourlyDataDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.util.Map;

@Mapper(componentModel = "spring")
public interface FcstDayDTOMapper {

    @Mapping(source = "day_long", target = "day")
    @Mapping(source = "date", target = "date", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "tmin", target = "temperatureMin")
    @Mapping(source = "tmax", target = "temperatureMax")
    @Mapping(source = "condition", target = "condition")
    @Mapping(source = "hourly_data", target = "allHour")
    DayInfoBO toBo(final FcstDayDTO fcstDayDTO);

    @Named("stringToLocalDate")
    default LocalDate stringToLocalDate(final String string) {
        return LocalDate.parse(string.replace(".", "-"));
    }

    Map<String, HourInfoBo> mapHourlyData(final Map<String, HourlyDataDTO> hourlyData);
}
