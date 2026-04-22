package nextoo.academy.weathersport.data.repository;

import nextoo.academy.weathersport.bo.WeatherType;
import nextoo.academy.weathersport.data.entity.SportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SportRepository extends JpaRepository<SportEntity, Integer> {
    List<SportEntity> findByIndoorTrue();
    List<SportEntity> findByPreferencesWeatherType(final WeatherType weather);
    List<SportEntity> findByPreferencesWeatherTypeInAndIndoorTrue(final List<WeatherType> weather);
    List<SportEntity> findByPreferencesWeatherTypeInAndOutdoorTrue(final List<WeatherType> weather);
    List<SportEntity> findByPreferencesWeatherTypeIn(final List<WeatherType> weather);
}