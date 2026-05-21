package com.example.schoolmanagementsoftware.Repository;

import com.example.schoolmanagementsoftware.Model.CourseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<CourseModel, Integer> {
    CourseModel findCourseModelById(Integer id);
    List<CourseModel> findCourseModelsByName(String name);
}
