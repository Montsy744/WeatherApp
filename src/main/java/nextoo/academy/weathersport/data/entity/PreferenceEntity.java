package nextoo.academy.weathersport.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import nextoo.academy.weathersport.model.bo.WeatherType;

@Getter
@Setter
@Entity
@Table( name = "preferences")
public class PreferenceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "weather_type")
    private WeatherType weatherType;

    @ManyToOne(fetch = FetchType.LAZY) //par défaut pas appelé mais si on l'appelle alors ca le charge
    @JoinColumn(name = "id_sport", referencedColumnName = "id")
    private SportEntity sport;


    public static PreferenceEntity create(final SportEntity sport, final WeatherType weatherType) {
        final PreferenceEntity preferenceEntity = new PreferenceEntity();
        preferenceEntity.setSport(sport);
        preferenceEntity.setWeatherType(weatherType);
        return preferenceEntity;
    }
}
