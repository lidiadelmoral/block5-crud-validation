package nter.formacion.block5crudvalidation.Person.application.mapper;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.entity.PersonEntityJpa;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public abstract class PersonMapperJpa {

    public abstract PersonEntityJpa toJpa(PersonEntity personEntity);
    public abstract PersonEntity toDomain(PersonEntityJpa personEntityJpa);

}
