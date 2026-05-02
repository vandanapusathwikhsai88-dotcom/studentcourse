package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {


    @Query("select s from Student s join s.courses c")
    List<Student> fetchStudentsWithCourses();
    List<Student> findByNameContainingIgnoreCase(String name);
}