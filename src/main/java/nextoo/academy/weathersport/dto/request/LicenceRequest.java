package nextoo.academy.weathersport.dto.request;

import java.time.LocalDate;

public record LicenceRequest(
        String firstname,
        String lastname,
        String sportName,
        LocalDate startDate,
        LocalDate endDate
) {}
