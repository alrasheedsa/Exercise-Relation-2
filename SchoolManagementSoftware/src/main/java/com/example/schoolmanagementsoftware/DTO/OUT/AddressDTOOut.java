package com.example.schoolmanagementsoftware.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTOOut {
    private String area;
    private String street;
    private Integer buildingNumber;
}