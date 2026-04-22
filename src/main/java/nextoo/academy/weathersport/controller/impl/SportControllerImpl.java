package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.SportController;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;
import nextoo.academy.weathersport.service.database.SportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class SportControllerImpl implements SportController {

    private final SportService service;

    @Override
    public ResponseEntity<List<SportBasicResponse>> getAllSports() {
        return ResponseEntity.of(Optional.ofNullable(service.getAllSports()));
    }

    @Override
    public ResponseEntity<List<SportBasicResponse>> getByIndoorTrue() {
        return ResponseEntity.of(Optional.ofNullable(service.findByIndoorTrue()));
    }

    @Override
    public ResponseEntity<List<SportResponse>> getByPreference(final String weather) {
        return ResponseEntity.of(Optional.ofNullable(service.getByPreference(weather)));
    }

    @Override
    public ResponseEntity<List<SportResponse>> getByPreference(final String weathers, final String where) {
        return ResponseEntity.of(Optional.ofNullable(service.getByPreferenceInOut(weathers, where)));
    }
}
