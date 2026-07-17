package com.example.demo.exception;

import com.sun.jdi.request.DuplicateRequestException;

public class DuplicateEmailException extends DuplicateRequestException {
  public DuplicateEmailException(String email) {
    super("Student with email '" + email + "' already exists.");
  }
}
