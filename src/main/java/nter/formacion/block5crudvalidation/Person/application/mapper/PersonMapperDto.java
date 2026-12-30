package nter.formacion.block5crudvalidation.Person.application.mapper;

import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonUpdateDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output.PersonOutputDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class PersonMapperDto {

    public abstract PersonEntity toDomain(PersonInputDto personInputDto);
    public abstract PersonOutputDto toOutput(PersonEntity personEntity);
    public abstract List<PersonOutputDto> toOutputList(List<PersonEntity> personEntities);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract void updateEntityFromDto(PersonUpdateDto dto, @MappingTarget PersonEntity personEntity);
}
