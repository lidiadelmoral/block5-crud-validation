package nter.formacion.block5crudvalidation.Person.domain.repository;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;

import java.util.List;
import java.util.Optional;

public interface PersonReadRepository {

    Optional<PersonEntity> readById(Long id);
    Optional<PersonEntity> readByName(String name);
    List<PersonEntity> readAll();


}
