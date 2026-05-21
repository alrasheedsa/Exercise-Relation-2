package com.example.schoolmanagementsoftware.Repository;

import com.example.schoolmanagementsoftware.Model.TeacherModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<TeacherModel, Integer> {
    TeacherModel findTeacherModelById(Integer id);
}