package com.example.demo.controller;

import com.example.demo.service.StudentService;
import com.example.demo.model.Student;

import org.springframework.web.bind.annotation.*;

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
	public Student create(@RequestBody Student student) {
    	return service.saveStudent(student);
	}
}