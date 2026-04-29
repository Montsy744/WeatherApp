package nextoo.academy.weathersport.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jdk.jfr.BooleanFlag;
import nextoo.academy.weathersport.enumeration.WeatherType;

import java.util.List;

public record SportRequest(
        @NotNull
        @NotBlank
        @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères")
        String name,

        boolean indoor,
        boolean outdoor,

        @NotNull
        @Size(min = 1, max = 4)
        List<WeatherType> preferences
) {

    public SportRequest {
        if (!indoor && !outdoor) {
            throw new IllegalArgumentException(
                    "Au moins un des deux champs indoor ou outdoor doit être true"
            );
        }
    }
}
