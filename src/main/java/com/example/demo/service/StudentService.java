package com.example.demo.service;

//import org.springframework.stereotyoe.Service;
import org.springframework.stereotype.Service;
import com.example.demo.repository.StudentRepository;
import com.example.demo.model.Student;
import com.example.demo.dto.request.CreateStudentRequest;
import com.example.demo.dto.response.StudentResponse;
import com.example.demo.mapper.StudentMapper;

import java.util.List;

@Service
public class StudentService{
    private final StudentRepository repository;
    
    public StudentService(StudentRepository repository){
        this.repository = repository;
    }
    
    public List<Student> getAllStudents(){
        return repository.findAll();
    }
    
    public Student saveStudent( Student student){
        return repository.save(student);
    }
    
    public StudentResponse create(CreateStudentRequest request) {

   	 Student student = StudentMapper.toModel(request);

   	 repository.save(student);

   	 return StudentMapper.toResponse(student);
	}
}