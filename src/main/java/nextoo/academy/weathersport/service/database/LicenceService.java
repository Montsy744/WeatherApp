package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;

public interface LicenceService {
    LicenseResponse creatLicence(final LicenceRequest request);
    LicenseResponse updateLicence(final LicenceRequest request);
}
