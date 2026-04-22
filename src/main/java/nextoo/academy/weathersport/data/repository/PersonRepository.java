package nextoo.academy.weathersport.data.repository;

import nextoo.academy.weathersport.data.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<PersonEntity, Integer> {
    Optional<PersonEntity> findByFirstNameAndLastName(final String firstName, final String lastName);
}
