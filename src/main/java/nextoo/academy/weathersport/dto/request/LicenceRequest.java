package nextoo.academy.weathersport.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LicenceRequest(
        String firstname,
        String lastname,
        String sportName,

        @NotNull
        LocalDate startDate,

        @NotNull
        LocalDate endDate
) {
    public LicenceRequest {
        if(startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("la date de départ doit être inférieure a la date de fin");
        }
    }
}
