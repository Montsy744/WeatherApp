package nextoo.academy.weathersport.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record LicenceRequest(

        @NotNull
        @NotBlank
        @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères")
        String firstname,

        @NotNull
        @NotBlank
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
        String lastname,

        @NotNull
        @NotBlank
        @Size(max = 50, message = "Le nom du sport ne doit pas dépasser 50 caractères")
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
