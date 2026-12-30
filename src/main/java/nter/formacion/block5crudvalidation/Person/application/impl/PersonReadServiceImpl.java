package nter.formacion.block5crudvalidation.Person.application.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonReadService;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperDto;
import nter.formacion.block5crudvalidation.Person.domain.PersonEntity;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonReadRepositoryImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonReadServiceImpl implements PersonReadService {


    private final PersonReadRepositoryImpl personReadRepository;

    @Override
    public PersonEntity readById(Long id) {

        return personReadRepository
                .readById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Person not found with id: " + id
        ));

    }

    @Override
    public PersonEntity readByName(String name) {

        return personReadRepository
                .readByName(name)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Person not found with name: " + name
                        ));
    }

    @Override
    public List<PersonEntity> readAll() {
        return personReadRepository.readAll();
    }
}
