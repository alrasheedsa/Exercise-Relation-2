package com.example.schoolmanagementsoftware.DTO.IN;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTOIN {

    @NotEmpty(message = "Area must not be empty")
    private String area;

    @NotEmpty(message = "Street must not be empty")
    private String street;

    @NotNull(message = "Building number must not be null")
    @Min(value = 1, message = "Building number must be at least 1")
    private Integer buildingNumber;
}
