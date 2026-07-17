package com.example.demo.dto.request;

import jakarta.validation.constraints.*;

public record CreateStudentRequest(
    
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 to 50 characters")
    String name,
    
    @Positive(message = "Roll number must be greater than 0")
    int rollNo,
    
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age must  not exceed 100" )
    int age,
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    String email,
    
    @NotBlank(message = "Subject is required (e.g. math, physics) ")
    @Size(max = 50, message = "Subject must not exceed 50 characters")
    String subject 
){
    
}