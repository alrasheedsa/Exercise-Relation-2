package com.example.schoolmanagementsoftware.DTO.IN;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDTOIN {

    @NotEmpty(message = "Name must not be empty")
    @Size(min = 3, max = 40, message = "Name must be between 3 to 40 characters")
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @NotEmpty(message = "Email must not be empty")
    @Email(message = "Invalid Email format")
    private String email;

    @NotNull(message = "Salary must not be null")
    @Min(value = 0, message = "Salary must be at least 0")
    private Double salary;
}