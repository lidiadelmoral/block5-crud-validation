package nter.formacion.block5crudvalidation.Person.infrastructure.controller;

import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonCreateService;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output.PersonOutputDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/person")
public class PersonController {

    private final PersonCreateService personCreateService;
    private final PersonMapperDto personMapperDto;

    @PostMapping
    public ResponseEntity<PersonOutputDto> create(@RequestBody PersonInputDto personInputDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(personMapperDto
                        .toOutput(personCreateService
                                .create(personInputDto)));
    }

}
