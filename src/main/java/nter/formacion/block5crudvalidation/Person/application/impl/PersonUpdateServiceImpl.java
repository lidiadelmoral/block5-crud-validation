package nter.formacion.block5crudvalidation.Person.application.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonUpdateService;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperDto;
import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonUpdateDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonReadRepositoryImpl;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonUpdateRepositoryImpl;
import nter.formacion.block5crudvalidation.shared.exception.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PersonUpdateServiceImpl implements PersonUpdateService {

    private final PersonMapperDto personMapperDto;
    private final PersonUpdateRepositoryImpl personUpdateRepository;
    private final PersonReadRepositoryImpl personReadRepository;

    @Override
    public PersonEntity update(Long id, PersonUpdateDto personInputDto) {
        PersonEntity existingPerson = personReadRepository.readById(id)
                .orElseThrow(() ->
                new EntityNotFoundException(
                        "Person not found with id: " + id
                        ));

        personMapperDto.updateEntityFromDto(personInputDto, existingPerson);

        return personUpdateRepository.update(existingPerson);
    }
}
