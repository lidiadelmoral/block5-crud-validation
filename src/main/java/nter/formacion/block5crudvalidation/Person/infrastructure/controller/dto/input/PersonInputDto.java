package nter.formacion.block5crudvalidation.Person.infrastructure.controller.dto.input;

import jakarta.validation.constraints.NotNull;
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
public class PersonInputDto {

    @NotNull
    private String name;
    @NotNull
    private String city;
    @NotNull
    private int age;
    @NotNull
    @Size(min = 6, max = 10)
    private String username;
    @NotNull
    private String password;
    private String surname;
    @NotNull
    private String companyEmail;
    @NotNull
    private String personalEmail;
    @NotNull
    private boolean active;
    @NotNull
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;

}
