package nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input;


import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonUpdateDto {

    private Long id;
    private String name;
    private String city;
    private Integer age;
    @Size(min = 6, max = 10)
    private String username;
    private String password;
    private String surname;
    private String companyEmail;
    private String personalEmail;
    private Boolean active;
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;

}
