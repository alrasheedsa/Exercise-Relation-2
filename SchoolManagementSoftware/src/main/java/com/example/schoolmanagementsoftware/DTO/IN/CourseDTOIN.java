package com.example.schoolmanagementsoftware.DTO.IN;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTOIN {

    @NotEmpty(message = "Course name must not be empty")
    private String name;
}