package nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonUpdateDto {

    private String name;
    private String city;
    private Integer age;


}
