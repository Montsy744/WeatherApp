package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.LicencePutRequest;
import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import nextoo.academy.weathersport.enumeration.WeatherType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/licensees")
public interface LicenceController {
    @GetMapping("/")
    ResponseEntity<List<LicenseResponse>> getLicences();

    @GetMapping("/criteria")
    ResponseEntity<List<LicenseResponse>> findAllByCriteria(
            @RequestParam(required = false) final String isActive,
            @RequestParam(required = false) final String sportName,
            @RequestParam(required = false) final String indoor,
            @RequestParam(required = false) final String outdoor,
            @RequestParam(required = false) final List<WeatherType> weatherTypeList
    );

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<LicenseResponse> creat(@RequestBody LicenceRequest request);

    @PutMapping("/{idPersone}/{idSport}")
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<LicenseResponse> update(
            @PathVariable Integer idPersone,
            @PathVariable Integer idSport,
            @RequestBody LicencePutRequest request
    );
}
