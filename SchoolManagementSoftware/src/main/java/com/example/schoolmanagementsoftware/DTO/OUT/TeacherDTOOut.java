package com.example.schoolmanagementsoftware.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDTOOut {
    private String name;
    private String email;
    private AddressDTOOut address;
    private List<CourseDTOOut> courses;
}