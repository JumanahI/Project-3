package com.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    private Integer id;

    @NotEmpty(message = "Phone number cannot be empty")
    @Pattern(
            regexp = "^05\\d{8}$",
            message = "Phone number must start with 05 and be exactly 10 digits long"
    )
    private String phoneNumber;

    @OneToOne(cascade = CascadeType.ALL , mappedBy = "customer")
    @PrimaryKeyJoinColumn
    private User user;

    @OneToMany(cascade = CascadeType.ALL , mappedBy = "customer")
    @JsonIgnore
    private Set<Account> accountSet;
}
