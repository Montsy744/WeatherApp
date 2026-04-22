package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.data.entity.LicenseeEntity;

import java.time.LocalDate;

@Builder
public record LicenseResponse (
        Integer idPerson,
        Integer idSport,
        LocalDate startDate,
        LocalDate endDate
) {
    public static LicenseResponse from(LicenseeEntity licensee) {
        return LicenseResponse.builder()
                .idPerson(licensee.getPerson().getId())
                .idSport(licensee.getSport().getId())
                .startDate(licensee.getStartDateLicense())
                .endDate(licensee.getEndDateLicense())
                .build();
    }
}
