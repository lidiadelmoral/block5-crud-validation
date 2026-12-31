package nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonOutputDto {

    private Long id;
    private String name;
    private String city;
    private int age;
    private String username;
    private String password;
    private String surname;
    private String companyEmail;
    private String personalEmail;
    private boolean active;
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;

}
