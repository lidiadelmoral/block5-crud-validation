package nter.formacion.block5crudvalidation.Person.domain;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {

    private Long id;
    private String name;
    private String city;
    private int age;

}
