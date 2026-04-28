package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/licensees")
public interface LicenceController {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<LicenseResponse> creat(@RequestBody LicenceRequest request);

    @PutMapping
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<LicenseResponse> update(@RequestBody LicenceRequest request);
}
