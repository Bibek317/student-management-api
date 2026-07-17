package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationExceptionResponseDto(
    LocalDateTime timeStamp,
    int status,
    String error,
    String message,
    String path,
    Map<String, String> fieldError) {}
