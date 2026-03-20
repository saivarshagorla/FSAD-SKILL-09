package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.exception.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("ID must be positive");
        }

        if (id == 1) {
            return new Student(1, "Sai Varsha");
        }

        throw new StudentNotFoundException("Student not found with ID: " + id);
    }
}