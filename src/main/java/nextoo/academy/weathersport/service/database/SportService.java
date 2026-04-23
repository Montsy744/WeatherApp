package nextoo.academy.weathersport.service.database;

import nextoo.academy.weathersport.dto.request.SportRequest;
import nextoo.academy.weathersport.dto.response.database.SportBasicResponse;
import nextoo.academy.weathersport.dto.response.database.SportResponse;

import java.util.List;

public interface SportService {
    List<SportBasicResponse> getAllSports();
    List<SportBasicResponse> findByIndoorTrue();
    List<SportResponse> getByPreference(final String weather);
    List<SportResponse> getByPreferenceInOut(final String weathers, final String where);
    SportResponse createSport(final SportRequest request);
    SportResponse deleteSport(final String name);
}
