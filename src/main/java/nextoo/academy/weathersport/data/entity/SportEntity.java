package nextoo.academy.weathersport.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "sports")
public class SportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(columnDefinition = "boolean default false")
    private boolean indoor;

    @Column(columnDefinition = "boolean default false")
    private boolean outdoor;

    @OneToMany(mappedBy = "sport", cascade = CascadeType.ALL, orphanRemoval = true)
    List<PreferenceEntity> preferences;

    public static SportEntity create(final String name, final boolean indoor, final boolean outdoor , final List<PreferenceEntity> preferences) {
        final SportEntity sport = new SportEntity();
        sport.name = name;
        sport.indoor = indoor;
        sport.outdoor = outdoor;
        sport.preferences = preferences;
        return sport;
    }
}
