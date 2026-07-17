package com.example.demo.service;

// import org.springframework.stereotyoe.Service;
import com.example.demo.dto.request.CreateStudentRequest;
import com.example.demo.dto.response.StudentResponse;
import com.example.demo.exception.DuplicateEmailException;
import com.example.demo.exception.DuplicateRollNoException;
import com.example.demo.exception.ResourcesNotFoundException;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
  private final StudentRepository repository;

  public StudentService(StudentRepository repository) {
    this.repository = repository;
  }

  public List<StudentResponse> getAllStudents() {
    return repository.findAll().stream().map(StudentMapper::toResponse).toList();
  }

  public StudentResponse create(CreateStudentRequest request) {

    /* student = StudentMapper.toStudent(request);

    repository.save(student);)*/
    if (repository.existsByRollNo(request.rollNo())) {
      throw new DuplicateRollNoException(request.rollNo());
    }
    if (repository.existsByEmail(request.email())) {
      throw new DuplicateEmailException(request.email());
    }

    return StudentMapper.toResponse(repository.save(StudentMapper.toStudent(request)));
  }

  public StudentResponse findById(Long id) {
    return repository
        .findById(id)
        .map(StudentMapper::toResponse)
        .orElseThrow(
            () -> new ResourcesNotFoundException("Student with id '" + id + "' not found."));
  }

  public StudentResponse findByName(String name) {
    return repository
        .findByName(name)
        .map(StudentMapper::toResponse)
        .orElseThrow(
            () -> new ResourcesNotFoundException("Student with name '" + name + "' not found"));
  }
}
