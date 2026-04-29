package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.entity.PersonEntity;

public interface PersonService {
    PersonEntity findPersonByRequest(final LicenceRequest request);
    PersonEntity findPersonByRequestOrThrow(final LicenceRequest request);
}
