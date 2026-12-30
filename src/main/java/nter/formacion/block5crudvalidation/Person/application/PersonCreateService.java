package nter.formacion.block5crudvalidation.Person.application;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;

public interface PersonCreateService {

    PersonEntity create(PersonInputDto inputDto);

}
