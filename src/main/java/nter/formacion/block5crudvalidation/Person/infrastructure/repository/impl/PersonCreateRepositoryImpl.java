package nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperJpa;
import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.domain.repository.PersonCreateRepository;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.repository.PersonRepositoryJpa;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PersonCreateRepositoryImpl implements PersonCreateRepository {

    private final PersonRepositoryJpa personRepositoryJpa;
    private final PersonMapperJpa personMapperJpa;

    @Override
    public PersonEntity create(PersonEntity person) {

        return personMapperJpa
                .toDomain(personRepositoryJpa
                        .save(personMapperJpa
                                .toJpa(person)));
    }
}
