package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/students")
    public String list(Model model){
        model.addAttribute("students",service.joinData());
        return "students";
    }

    @GetMapping("/add")
    public String form(Model model){
        model.addAttribute("student",new Student());
        model.addAttribute("courses",courseRepository.findAll());
        return "addStudent";
    }

    @PostMapping("/save")
    public String save(@RequestParam(value="id",required=false)Long id,
                       @RequestParam String name,
                       @RequestParam int age,
                       @RequestParam List<Long> courseIds,
                       RedirectAttributes ra){

        service.saveStudent(id,name,age,courseIds);

        ra.addFlashAttribute("msg",(id!=null)?"Student updated successfully":"Student added successfully");
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id,Model model){
        model.addAttribute("student",service.getById(id));
        model.addAttribute("courses",courseRepository.findAll());
        return "addStudent";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword")String keyword,Model model){
        model.addAttribute("students",service.search(keyword));
        return "students";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,RedirectAttributes ra){
        service.delete(id);
        ra.addFlashAttribute("msg","Student deleted successfully");
        return "redirect:/students";
    }
}