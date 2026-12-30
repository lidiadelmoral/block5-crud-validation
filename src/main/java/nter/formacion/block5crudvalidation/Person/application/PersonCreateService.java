package nter.formacion.block5crudvalidation.Person.application;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import org.springframework.stereotype.Service;

@Service
public interface PersonCreateService {

    PersonEntity create(PersonInputDto inputDto);

}
