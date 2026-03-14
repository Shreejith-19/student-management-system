package com.example.student_management.service;

import com.example.student_management.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Optional<Student> getStudentById(Long id);

    List<Student> getStudentsByCourse(String course);
}