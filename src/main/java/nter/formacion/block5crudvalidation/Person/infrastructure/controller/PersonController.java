package nter.formacion.block5crudvalidation.Person.infrastructure.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nter.formacion.block5crudvalidation.Person.application.PersonCreateService;
import nter.formacion.block5crudvalidation.Person.application.PersonDeleteService;
import nter.formacion.block5crudvalidation.Person.application.PersonReadService;
import nter.formacion.block5crudvalidation.Person.application.PersonUpdateService;
import nter.formacion.block5crudvalidation.Person.application.mapper.PersonMapperDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonInputDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input.PersonUpdateDto;
import nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output.PersonOutputDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/persons")
public class PersonController {

    private final PersonCreateService personCreateService;
    private final PersonMapperDto personMapperDto;
    private final PersonReadService personReadService;
    private final PersonUpdateService personUpdateService;
    private final PersonDeleteService personDeleteService;

    @PostMapping
    public ResponseEntity<PersonOutputDto> create(@Valid @RequestBody PersonInputDto personInputDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(personMapperDto
                        .toOutput(personCreateService
                                .create(personInputDto)));
    }

    @GetMapping
    public ResponseEntity<List<PersonOutputDto>> getAll(){
        return ResponseEntity
                .ok(personMapperDto
                        .toOutputList(personReadService
                                .readAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonOutputDto> readById(@PathVariable Long id){
        return ResponseEntity
                .ok(personMapperDto
                        .toOutput(personReadService
                                .readById(id)));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<PersonOutputDto> readByName(@PathVariable String name){
        return ResponseEntity
                .ok(personMapperDto
                        .toOutput(personReadService
                                .readByName(name)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonOutputDto> update(@Valid @PathVariable Long id, @Valid @RequestBody PersonUpdateDto personInputDto){
        return ResponseEntity
                .ok(personMapperDto
                        .toOutput(personUpdateService
                                .update(id, personInputDto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        personDeleteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
