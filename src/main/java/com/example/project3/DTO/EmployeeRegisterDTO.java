package com.example.project3.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeRegisterDTO {

    @NotEmpty
    @Size(min = 4, max = 10)
    private String username;

    @NotEmpty
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$"
    )
    private String password;

    @NotEmpty
    private String name;

    @Email
    @NotEmpty
    private String email;

    @NotEmpty
    private String position;

    @NotNull
    @Positive
    private Double salary;
}
