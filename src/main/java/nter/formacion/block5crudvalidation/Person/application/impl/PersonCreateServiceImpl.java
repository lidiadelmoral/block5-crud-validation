package nter.formacion.block5crudvalidation.Person.application.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonCreateService;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperDto;
import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonCreateRepositoryImpl;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonCreateServiceImpl implements PersonCreateService {

    private final PersonCreateRepositoryImpl personCreateRepository;
    private final PersonMapperDto personMapperDto;

    @Override
    public PersonEntity create(PersonInputDto inputDto) {


        return personCreateRepository
                .create(personMapperDto
                        .toDomain(inputDto));
    }
}
