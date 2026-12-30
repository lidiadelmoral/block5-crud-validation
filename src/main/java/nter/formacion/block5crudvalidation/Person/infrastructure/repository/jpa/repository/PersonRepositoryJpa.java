package nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.repository;

import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.entity.PersonEntityJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;

import java.util.Optional;

public interface PersonRepositoryJpa extends JpaRepository<PersonEntityJpa, Long> {
    Optional<PersonEntityJpa> findByNameLike(@NonNull String name);
}
