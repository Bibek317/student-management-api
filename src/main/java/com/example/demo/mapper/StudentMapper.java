package com.example.demo.mapper;

import com.example.demo.model.Student;
import com.example.demo.dto.response.StudentResponse;
import com.example.demo.dto.request.CreateStudentRequest;

public class StudentMapper{
    public static Student toModel(CreateStudentRequest dto){
        Student s = new Student();
        s.setName(dto.name());
        s.setRollNo(dto.rollNo());
        s.setAge(dto.age());
        s.setEmail(dto.email());
        s.setSubject(dto.subject());
        
        return s;
    }
    
    public static StudentResponse toResponse(Student s){
        return new StudentResponse(
            s.getId(),
            s.getName(),
            s.getRollNo(),
            s.getAge(),
            s.getEmail(),
            s.getSubject()
        );
    }
}