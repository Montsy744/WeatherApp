package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.dto.request.LicenceRequest;
import nextoo.academy.weathersport.dto.response.database.LicenseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/licensees")
public interface LicenceController {
    @PostMapping
    ResponseEntity<LicenseResponse> creat(@RequestBody LicenceRequest request);

    @PutMapping
    ResponseEntity<LicenseResponse> update(@RequestBody LicenceRequest request);
}
