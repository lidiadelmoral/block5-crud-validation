package nter.formacion.block5crudvalidation.Person.application;


import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;

import java.util.List;

public interface PersonReadService {

    PersonEntity readById(Long id);
    PersonEntity readByName(String name);
    List<PersonEntity> readAll();

}
