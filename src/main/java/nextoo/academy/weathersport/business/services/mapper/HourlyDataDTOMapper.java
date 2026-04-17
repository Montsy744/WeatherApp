package nextoo.academy.weathersport.business.services.mapper;

import nextoo.academy.weathersport.dto.response.HourInfoDTOResp;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.HourlyDataDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HourlyDataDTOMapper {

    @Mapping(source = "CONDITION", target = "condition")
    @Mapping(source = "TMP2m", target = "temperature")
    @Mapping(source = "WNDSPD10m", target = "wind_speed")
    HourInfoDTOResp toDTOResp(final HourlyDataDTO hourlyDataDTO);
}
