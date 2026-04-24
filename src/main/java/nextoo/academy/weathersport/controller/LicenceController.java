package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.model.wrapper.criteria.LicenceCriteriaWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/licensees")
public interface LicenceController {
    @GetMapping("/criteria")
    ResponseEntity<List<LicenseResponse>> findAllByCriteria(
            @RequestParam final String isActive,
            @RequestParam final String sportName,
            @RequestParam(required = false) final String indoor,
            @RequestParam(required = false) final String outdoor,
            @RequestParam final String weatherTypeList
    );

    @PostMapping
    ResponseEntity<LicenseResponse> creat(@RequestBody LicenceRequest request);

    @PutMapping
    ResponseEntity<LicenseResponse> update(@RequestBody LicenceRequest request);
}
