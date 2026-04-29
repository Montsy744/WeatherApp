package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.entity.SportEntity;
import nextoo.academy.weathersport.enumeration.WeatherType;

import java.util.List;

public interface LicenceService {
    List<LicenseResponse> findAllByCriteria(final String isActive, final String sportName, final String indoor, final String outdoor, final List<WeatherType> weatherTypeList);
    LicenseResponse creatLicence(final LicenceRequest request);
    LicenseResponse updateLicence(final LicenceRequest request);
    void deleteAllLicenceBySport(final SportEntity sportEntity);
}
