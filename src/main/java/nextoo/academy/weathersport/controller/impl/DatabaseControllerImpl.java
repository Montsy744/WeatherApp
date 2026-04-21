package nextoo.academy.weathersport.controller.impl;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.controller.DatabaseController;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.response.SportResponse;
import nextoo.academy.weathersport.service.database.DatabaseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.Repeatable;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class DatabaseControllerImpl implements DatabaseController {

    private final DatabaseService service;

    @Override
    public ResponseEntity<List<SportResponse>> getAllSports() {
        return ResponseEntity.of(Optional.ofNullable(service.getAllSports()));
    }
}
