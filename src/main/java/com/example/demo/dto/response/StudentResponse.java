package com.example.demo.dto.response;

public record StudentResponse(
    Long id,
    String name,
    int rollNo,
    int age,
    String email,
    String subject
){}