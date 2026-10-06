package com.example.placement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.placement.entity.Student;
import com.example.placement.repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getStudents() {
        return repo.findAll();
    }
    public int getStudentSolvedCount(int studentId) {
        return 0;
    }
}