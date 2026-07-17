package com.example.demo.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Student{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @NotBlank
    @Column(nullable = false)
    @Size(min = 3, max = 50)
    private String name;
    
    @Positive
    @Column(nullable = false)
    private int rollNo;
    
    @Min(18)
    @Max(100)
    private int age;
    
    @NotBlank
    @Column(nullable = false, unique = true)
    @Email
    private String email;
    
    @NotBlank
    @Column(nullable = false)
    @Size(max = 50)
    private String subject;
    
    public Student(){}
    public Student(String name, int rollNo, int age, String email, String subject){
        
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.email = email;
        this.subject = subject;
    }
    
    public long getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public int getRollNo(){
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }
    
    public int getAge(){
        return age;
    }
    
    public void setAge(int age ){
        this.age = age;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public String getSubject(){
        return subject;
    }
    
    public void setSubject(String subject){
        this.subject = subject;
    }
}