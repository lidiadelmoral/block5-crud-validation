package nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperJpa;
import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.domain.repository.PersonReadRepository;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.repository.PersonRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PersonReadRepositoryImpl implements PersonReadRepository {

    private final PersonRepositoryJpa personRepositoryJpa;
    private final PersonMapperJpa personMapperJpa;

    @Override
    public Optional<PersonEntity> readById(Long id) {
        // propago, convierto a dominio si me deja
        return personRepositoryJpa.findById(id).map(personMapperJpa::toDomain);
    }

    @Override
    public Optional<PersonEntity> readByName(String name) {
        return personRepositoryJpa.findByNameLike(name).map(personMapperJpa::toDomain);
    }

    @Override
    public List<PersonEntity> readAll() {

        return personMapperJpa.toDomainList(personRepositoryJpa.findAll());
    }
}
