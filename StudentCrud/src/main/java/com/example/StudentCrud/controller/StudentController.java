package com.example.StudentCrud.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.StudentCrud.Repository.StudentRepository;
import com.example.StudentCrud.Dto.studentResponseDTO;
import com.example.StudentCrud.service.StudentService;
import com.example.StudentCrud.Dto.studentRequestDTO;
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/add")
    public ResponseEntity<studentResponseDTO> addStudent(@Valid @RequestBody studentRequestDTO dto) {
        studentResponseDTO response = studentService.addAllStudent(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}