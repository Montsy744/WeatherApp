package nextoo.academy.weathersport.data.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@IdClass(LicenseeId.class)
@Table(name = "licensees", schema = "weather")
public class LicenseeEntity {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_person", nullable = false)
    private PersonEntity person;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_sport", nullable = false)
    private SportEntity sport;

    @NotNull
    @Column(name = "start_date_license", nullable = false)
    private LocalDate startDateLicense;

    @NotNull
    @Column(name = "end_date_license", nullable = false)
    private LocalDate endDateLicense;


    public static LicenseeEntity create(final PersonEntity person, final SportEntity sport, final LocalDate startDate, final LocalDate endDate) {

        final LicenseeEntity licensee = new LicenseeEntity();
        licensee.person = person;
        licensee.sport = sport;
        licensee.startDateLicense = startDate;
        licensee.endDateLicense = endDate;

        return licensee;
    }
}