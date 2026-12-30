package nter.formacion.block5crudvalidation.Person.application;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonUpdateDto;

public interface PersonUpdateService {
    PersonEntity update(Long id, PersonUpdateDto personInputDto);
}
