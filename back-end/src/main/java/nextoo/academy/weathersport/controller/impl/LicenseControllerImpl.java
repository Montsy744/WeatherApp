package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.LicenceController;
import nextoo.academy.weathersport.dto.request.LicencePutRequest;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.enumeration.WeatherType;
import nextoo.academy.weathersport.service.database.LicenceService;
import nextoo.academy.weathersport.service.database.impl.LicenceServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class LicenseControllerImpl implements LicenceController {

    private final LicenceService service;

    @Override
    public ResponseEntity<List<LicenseResponse>> getLicences() {
        return ResponseEntity.of(Optional.ofNullable(service.findAll()));
    }

    @Override
    public ResponseEntity<List<LicenseResponse>> findAllByCriteria(final String isActive, final String sportName, final String indoor, final String outdoor, final List<WeatherType> weatherTypeList) {
        return ResponseEntity.of(Optional.ofNullable(service.findAllByCriteria(isActive, sportName, indoor, outdoor, weatherTypeList)));
    }

    @Override
    public ResponseEntity<LicenseResponse> creat(final LicenceRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.creat(request)));
    }

    @Override
    public ResponseEntity<LicenseResponse> update(final Integer idPersone, final Integer idSport, final LicencePutRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.update(idPersone, idSport, request)));
    }
}
