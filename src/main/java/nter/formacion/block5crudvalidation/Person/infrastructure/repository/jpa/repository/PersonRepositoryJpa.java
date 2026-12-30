package nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.repository;

import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.entity.PersonEntityJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepositoryJpa extends JpaRepository<PersonEntityJpa, Long> {
}
