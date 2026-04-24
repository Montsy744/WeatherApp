package nextoo.academy.weathersport.data.repository;

import nextoo.academy.weathersport.model.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.SportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SportRepository extends JpaRepository<SportEntity, Integer> {
    List<SportEntity> findByIndoorTrue();
    Optional<SportEntity> findByName(final String name);
    List<SportEntity> findByPreferencesWeatherType(final WeatherType weather);
    List<SportEntity> findByPreferencesWeatherTypeInAndIndoorTrue(final List<WeatherType> weather);
    List<SportEntity> findByPreferencesWeatherTypeInAndOutdoorTrue(final List<WeatherType> weather);
    List<SportEntity> findByPreferencesWeatherTypeIn(final List<WeatherType> weather);
}