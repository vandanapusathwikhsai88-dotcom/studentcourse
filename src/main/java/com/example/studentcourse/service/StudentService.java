package com.example.studentcourse.service;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.StudentRepository;
import com.example.studentcourse.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private CourseRepository courseRepository;

    public List<Student> all() {
        return repo.findAll();
    }
    public List<Student> joinData(){
        return repo.fetchStudentsWithCourses();
    }

    public void saveStudent(Long id,String name,int age,List<Long> courseIds){
        Student s=(id!=null)?repo.findById(id).orElse(new Student()):new Student();
        s.setName(name);
        s.setAge(age);
        List<Course> courses=courseRepository.findAllById(courseIds);
        s.setCourses(courses);
        repo.save(s);
    }

    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Student> search(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }
}