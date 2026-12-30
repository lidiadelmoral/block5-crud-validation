package nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonOutputDto {

    private Long id;
    private String name;
    private String city;
    private int age;

}
