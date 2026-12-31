package nter.formacion.block5crudvalidation.Person.infrastructure.repository.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "person")
public class PersonEntityJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String city;
    private int age;
    @Column(nullable = false, length = 10)
    private String username;
    @Column(nullable = false)
    private String password;

    private String surname;
    @Column(nullable = false)
    private String companyEmail;
    @Column(nullable = false)
    private String personalEmail;
    @Column(nullable = false)
    private boolean active;
    @Column(nullable = false)
    private LocalDate createdDate;
    private String imageUrl;
    private LocalDate terminationDate;
}
