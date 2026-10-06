package com.example.placement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.placement.entity.Student;
import com.example.placement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @GetMapping
    public List<Student> getStudents() {
        return service.getStudents();
    }
}