package nextoo.academy.weathersport.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DataRequest(

        @NotNull
        @NotBlank
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
        String cityName,

        @NotNull
        @Min(1)
        Integer numberDays
){}
