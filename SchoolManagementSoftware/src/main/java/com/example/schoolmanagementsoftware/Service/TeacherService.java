package com.example.schoolmanagementsoftware.Service;

import com.example.schoolmanagementsoftware.Api.ApiException;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Model.TeacherModel;
import com.example.schoolmanagementsoftware.Model.CourseModel;
import com.example.schoolmanagementsoftware.DTO.IN.TeacherDTOIN;
import com.example.schoolmanagementsoftware.DTO.OUT.TeacherDTOOut;
import com.example.schoolmanagementsoftware.DTO.OUT.AddressDTOOut;
import com.example.schoolmanagementsoftware.DTO.OUT.CourseDTOOut;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<TeacherDTOOut> getAllTeachers() {
        List<TeacherDTOOut> dtos = new ArrayList<>();
        for (TeacherModel teacher : teacherRepository.findAll()) {
            dtos.add(convertToDTO(teacher));
        }return dtos;
    }

    public void addTeacher(TeacherDTOIN dto) {
        TeacherModel teacher = new TeacherModel();
        teacher.setName(dto.getName());
        teacher.setAge(dto.getAge());
        teacher.setEmail(dto.getEmail());
        teacher.setSalary(dto.getSalary());
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, TeacherDTOIN dto) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        teacher.setName(dto.getName());
        teacher.setAge(dto.getAge());
        teacher.setEmail(dto.getEmail());
        teacher.setSalary(dto.getSalary());
        teacherRepository.save(teacher);
    }

    public void deleteTeacher(Integer id) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }teacherRepository.delete(teacher);
    }

    public TeacherModel getTeacherDetails(Integer id) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }return teacher;
    }

    private TeacherDTOOut convertToDTO(TeacherModel teacher) {
        TeacherDTOOut dto = new TeacherDTOOut();
        dto.setName(teacher.getName());
        dto.setEmail(teacher.getEmail());

        if (teacher.getAddress() != null) {
            dto.setAddress(new AddressDTOOut(teacher.getAddress().getArea(), teacher.getAddress().getStreet(), teacher.getAddress().getBuildingNumber()));
        }

        List<CourseDTOOut> courseDTOs = new ArrayList<>();
        if (teacher.getCourses() != null) {
            for (CourseModel course : teacher.getCourses()) {
                courseDTOs.add(new CourseDTOOut(course.getName()));
            }
        }
        dto.setCourses(courseDTOs);
        return dto;
    }
}
