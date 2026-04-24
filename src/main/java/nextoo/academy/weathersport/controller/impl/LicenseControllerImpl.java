package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.LicenceController;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.service.database.impl.LicenceServiceImpl;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class LicenseControllerImpl implements LicenceController {

    private final LicenceServiceImpl service;

    @Override
    public ResponseEntity<List<LicenseResponse>> findAllByCriteria(LicenceCriteriaWrapper wrapper) {
        return null;
    }

    @Override
    public ResponseEntity<LicenseResponse> creat(final LicenceRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.creatLicence(request)));
    }

    @Override
    public ResponseEntity<LicenseResponse> update(final LicenceRequest request) {
        return ResponseEntity.of(Optional.ofNullable(service.updateLicence(request)));
    }
}
