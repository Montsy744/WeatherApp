package nextoo.academy.weathersport.dto.response.database;

import lombok.Builder;
import nextoo.academy.weathersport.entity.LicenseeEntity;
import nextoo.academy.weathersport.entity.PersonEntity;
import nextoo.academy.weathersport.entity.SportEntity;

import java.time.LocalDate;

@Builder
public record LicenseResponse (
        Integer idPerson,
        String firstName,
        String lastName,
        Integer idSport,
        String sportName,
        LocalDate startDate,
        LocalDate endDate
) {
    public static LicenseResponse from(final LicenseeEntity licensee) {
        return LicenseResponse.builder()
                .idPerson(licensee.getPerson().getId())
                .firstName(licensee.getPerson().getFirstName())
                .lastName(licensee.getPerson().getLastName())
                .idSport(licensee.getSport().getId())
                .sportName(licensee.getSport().getName())
                .startDate(licensee.getStartDateLicense())
                .endDate(licensee.getEndDateLicense())
                .build();
    }
}
