package nextoo.academy.weathersport.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import nextoo.academy.weathersport.bo.WeatherType;

@Getter
@Setter
@Entity
@Table( name = "preferences")
public class PreferenceEntity {
    @Id
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "weather_type")
    private WeatherType weatherType;

    @ManyToOne(fetch = FetchType.LAZY) //par défaut pas appelé mais si on l'appelle alors ca le charge
    @JoinColumn(name = "id_sport", referencedColumnName = "id")
    private SportEntity sport;
}
