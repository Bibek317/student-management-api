package com.example.demo.repository;

import com.example.demo.model.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
  boolean existsByRollNo(Integer rollNoInteger);

  boolean existsByEmail(String email);

  Optional<Student> findByName(String name);
}
