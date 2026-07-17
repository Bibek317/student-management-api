package com.example.demo.controller;

import com.example.demo.dto.request.CreateStudentRequest;
import com.example.demo.dto.response.StudentResponse;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @GetMapping
  public ResponseEntity<List<StudentResponse>> getAll() {
    return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
  }

  @PostMapping
  public ResponseEntity<StudentResponse> create(
      @Valid @RequestBody CreateStudentRequest studentRequest) {

    return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(studentRequest));
  }

  @GetMapping("/{id}")
  public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id) {
    return ResponseEntity.ok(studentService.findById(id));
  }

  @GetMapping("/search")
  public ResponseEntity<StudentResponse> getStudentByName(@RequestParam String name) {
    return ResponseEntity.ok(studentService.findByName(name));
  }
}
