package com.example.demo.exception;

public class DuplicateRollNoException extends DuplicateResourceException {

  public DuplicateRollNoException(Integer rollNoInteger) {
    super("Student with RollNo '" + rollNoInteger + "' Already exists.");
  }
}
