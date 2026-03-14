package com.example.student_management.controller;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("student", new Student());
        model.addAttribute("students", service.getAllStudents());

        return "index";
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student) {

        service.createStudent(student);

        return "redirect:/";
    }

    @GetMapping("/api/students")
    @ResponseBody
    public List<Student> getStudents() {

        return service.getAllStudents();
    }

    @PostMapping("/api/students")
    @ResponseBody
    public Student createStudent(@RequestBody Student student) {

        return service.createStudent(student);
    }
}