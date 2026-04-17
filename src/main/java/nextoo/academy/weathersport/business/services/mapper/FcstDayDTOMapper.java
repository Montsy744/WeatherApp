package nextoo.academy.weathersport.business.services.mapper;

import nextoo.academy.weathersport.dto.response.DayInfoDTOResp;
import nextoo.academy.weathersport.dto.response.HourInfoDTOResp;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.FcstDayDTO;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.HourlyDataDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Mapper(
        componentModel = "spring",
        uses = HourlyDataDTOMapper.class
)
public interface FcstDayDTOMapper {

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    @Mapping(source = "day_long", target = "day")
    @Mapping(source = "date", target = "date", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "tmin", target = "temperature_min")
    @Mapping(source = "tmax", target = "temperature_max")
    @Mapping(source = "condition", target = "condition")
    @Mapping(source = "hourly_data", target = "allHour")
    DayInfoDTOResp toDTOResp(final FcstDayDTO fcstDayDTO);
    @Named("stringToLocalDate")
    default LocalDate stringToLocalDate(final String string) {
        return LocalDate.parse(string, formatter);
    }

}
