package com.example.schoolmanagementsoftware.Controller;

import com.example.schoolmanagementsoftware.Api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.DTO.IN.CourseDTOIN;
import com.example.schoolmanagementsoftware.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId, @RequestBody @Valid CourseDTOIN courseDTOIN) {
        courseService.addCourse(teacherId, courseDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Course created and assigned successfully"));
    }

    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer courseId, @RequestBody @Valid CourseDTOIN courseDTOIN) {
        courseService.updateCourse(courseId, courseDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer courseId) {
        courseService.deleteCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }

    @GetMapping("/teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherNameByCourse(@PathVariable Integer courseId) {
        return ResponseEntity.status(200).body(courseService.getTeacherNameByCourseId(courseId));
    }

    @GetMapping("/teachers/{courseName}")
    public ResponseEntity<?> getTeachersByCourseName(@PathVariable String courseName) {
        return ResponseEntity.status(200).body(courseService.getTeachersByCourseName(courseName));
    }
}
