package nextoo.academy.weathersport.business.services.mapper;

import nextoo.academy.weathersport.dto.response.CityInfoDTOResp;
import nextoo.academy.weathersport.business.services.external.weatherapp.dto.CityInfoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalTime;

@Mapper(componentModel = "spring")
public interface CityInfoDtoMapper {

    @Mapping(source = "sunrise", target = "sunrise", qualifiedByName = "stringToLocaleTime")
    @Mapping(source = "sunset", target = "sunset", qualifiedByName = "stringToLocaleTime")
    CityInfoDTOResp toDTOResp(final CityInfoDTO cityInfoDTO);

    @Named("stringToLocaleTime")
    default LocalTime stringToLocale(final String string) {
        return LocalTime.parse(string);
    }
}
