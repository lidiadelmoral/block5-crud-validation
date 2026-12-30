package nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.domain.repository.PersonDeleteRepository;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.repository.PersonRepositoryJpa;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PersonDeleteRepositoryImpl implements PersonDeleteRepository {

    private final PersonRepositoryJpa personRepositoryJpa;

    @Override
    public void delete(Long id) {
        personRepositoryJpa.deleteById(id);
    }
}
