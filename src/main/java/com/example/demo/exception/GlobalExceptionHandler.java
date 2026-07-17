package com.example.demo.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(
            new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                ex.getMessage(),
                request.getRequestURI()));
  }

  @ExceptionHandler(DuplicateResourceException.class)
  public ResponseEntity<ErrorResponse> handleDuplicateException(
      DuplicateResourceException ex, HttpServletRequest request) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(
            new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                "Conflict happened",
                ex.getMessage(),
                request.getRequestURI()));
  }

  /*
  // Transform Duplicate exception into one  DuplicateResourceException
  @ExceptionHandler(DuplicateEmailException.class)
  public ResponseEntity<ErrorResponse> handleDuplicateEmail(DuplicateEmailException ex, HttpServletRequest request){
      return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(
          LocalDateTime.now(),
          HttpStatus.CONFLICT.value(),
          "Conflict happened",
          ex.getMessage(),
          request.getRequestURI()
      ));
  }*/

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ValidationExceptionResponseDto> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException ex, HttpServletRequest request) {

    /*Map<String, String> fieldErrors = new HashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(error -> fieldErrors.put(error.getField(),error.getDefaultMessage()));*/
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            new ValidationExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Validation failed",
                "One or more field are invalid",
                request.getRequestURI(),
                ex.getBindingResult().getFieldErrors().stream()
                    .collect(
                        Collectors.toMap(
                            error -> error.getField(), error -> error.getDefaultMessage()))));
  }

  @ExceptionHandler(ResourcesNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleResourcesNotFoundException(
      ResourcesNotFoundException ex, HttpServletRequest request) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(
            new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Resources not found",
                ex.getMessage(),
                request.getRequestURI()));
  }
}
