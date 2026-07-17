package com.example.demo.controller;

import com.example.demo.service.StudentService;
import com.example.demo.model.Student;
import com.example.demo.dto.response.StudentResponse;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.dto.request.CreateStudentRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController{
    
    private final StudentService service;
    
    public StudentController(StudentService service){
        this.service = service;
    }
    
    @GetMapping
    public List<Student> all(){
        return service.getAllStudents();
    }
    
    @PostMapping
	public ResponseEntity<StudentResponse> create( @Valid @RequestBody CreateStudentRequest studentRequest) {
        
        return ResponseEntity.ok(service.create(studentRequest));
	}
}