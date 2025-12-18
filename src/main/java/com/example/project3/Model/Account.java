package com.example.project3.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Account number cannot be empty")
    @Pattern(
            regexp = "^\\d{4}-\\d{4}-\\d{4}-\\d{4}$",
            message = "Account number must be in the format XXXX-XXXX-XXXX-XXXX"
    )
    @Column(columnDefinition = "varchar(40) not null")
    private String accountNumber;

    @NotNull(message = "Balance cannot be null")
    @Positive
    @Column(columnDefinition = "double not null")
    private Double balance;

    @Column(columnDefinition = "boolean default false")
    private Boolean isActive = false;

    @ManyToOne
    @JsonIgnore
    private Customer customer;


}
