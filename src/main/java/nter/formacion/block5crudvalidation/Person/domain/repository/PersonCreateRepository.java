package nter.formacion.block5crudvalidation.Person.domain.repository;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;

public interface PersonCreateRepository {

    PersonEntity create(PersonEntity person);
}
