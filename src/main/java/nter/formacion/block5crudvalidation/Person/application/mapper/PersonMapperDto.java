package nter.formacion.block5crudvalidation.Person.application.mapper;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output.PersonOutputDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class PersonMapperDto {

    public abstract PersonEntity toDomain(PersonInputDto personInputDto);
    public abstract PersonOutputDto toOutput(PersonEntity personEntity);
    public abstract List<PersonOutputDto> toOutputList(List<PersonEntity> personEntities);
}
