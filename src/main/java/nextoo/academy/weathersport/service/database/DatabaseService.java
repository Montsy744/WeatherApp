package nextoo.academy.weathersport.service.database;

import lombok.RequiredArgsConstructor;
import nextoo.academy.weathersport.data.entity.SportEntity;
import nextoo.academy.weathersport.data.repository.SportRepository;
import nextoo.academy.weathersport.dto.response.SportResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DatabaseService {

    private final SportRepository repository;

    public List<SportResponse> getAllSports() {
        List<SportEntity> sportEntities = repository.findAll();
        return sportEntities.stream()
                .map(SportResponse::from)
                .toList();
    }

}
