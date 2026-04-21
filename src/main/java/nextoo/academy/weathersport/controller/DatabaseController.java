package nextoo.academy.weathersport.controller;

import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.dto.response.SportResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/sports")
public interface DatabaseController {
    @GetMapping
    ResponseEntity<List<SportResponse>> getAllSports();
}
