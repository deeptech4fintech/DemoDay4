package com.example.studentapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;

        // adding data to DB (one time)
        repo.save(new Student(1, "Ravi"));
        repo.save(new Student(2, "Ram"));
        repo.save(new Student(3, "Ramesh"));
        repo.save(new Student(4, "Upeder"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return repo.findAll();
    }
}
