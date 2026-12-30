package nter.formacion.block5crudvalidation.Person.domain.repository;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;

public interface PersonPutRepository {

    PersonEntity update(PersonEntity person);
}
