package com.example.project3.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    private Integer id ;

    @NotEmpty(message = "Position cannot be empty")
    @Column(columnDefinition = "varchar(40) not null")
    private String position;

    @NotNull(message = "Salary cannot be empty")
    @Positive
    @Column(columnDefinition = "double not null")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL , mappedBy = "employee")
    @PrimaryKeyJoinColumn
    private User user;
}
