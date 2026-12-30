package nter.formacion.block5crudvalidation.Person.application.impl;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonDeleteService;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonDeleteRepositoryImpl;
import nter.formacion.block5crudvalidation.Person.infrastructure.repository.impl.PersonReadRepositoryImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PersonDeleteServiceImpl implements PersonDeleteService {

    private final PersonReadRepositoryImpl personReadRepository;
    private final PersonDeleteRepositoryImpl personDeleteRepository;

    @Override
    public void deleteById(Long id) {
        if (personReadRepository.readById(id).isEmpty())
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Person not found with id: " + id
            );
        }

        personDeleteRepository.delete(id);

    }
}
