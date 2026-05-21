package com.example.schoolmanagementsoftware.Service;

import com.example.schoolmanagementsoftware.Api.ApiException;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Model.CourseModel;
import com.example.schoolmanagementsoftware.Model.TeacherModel;
import com.example.schoolmanagementsoftware.DTO.IN.CourseDTOIN;
import com.example.schoolmanagementsoftware.Repository.CourseRepository;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<CourseModel> getAllCourses() {
        return courseRepository.findAll();
    }

    public void addCourse(Integer teacherId, CourseDTOIN dto) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(teacherId);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        CourseModel course = new CourseModel();
        course.setName(dto.getName());
        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void updateCourse(Integer courseId, CourseDTOIN dto) {
        CourseModel course = courseRepository.findCourseModelById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }
        course.setName(dto.getName());
        courseRepository.save(course);
    }

    public void deleteCourse(Integer courseId) {
        CourseModel course = courseRepository.findCourseModelById(courseId);

        if (course == null) {
            throw new ApiException("Course not found");
        }courseRepository.delete(course);
    }

    public String getTeacherNameByCourseId(Integer courseId) {
        CourseModel course = courseRepository.findCourseModelById(courseId);
        if (course == null) {
            throw new ApiException("Course not found");
        }return course.getTeacher() != null ? course.getTeacher().getName() : "No teacher assigned";
    }

    public List<String> getTeachersByCourseName(String courseName) {
        List<CourseModel> courses = courseRepository.findCourseModelsByName(courseName);
        List<String> teacherNames = new ArrayList<>();

        for (CourseModel course : courses) {

            if (course.getTeacher() != null) {
                teacherNames.add(course.getTeacher().getName());
            }
        }return teacherNames;
    }
}
