package com.johndiddles.springstarter.student;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final StudentMapping studentMapping;

    public StudentService(StudentRepository repository, StudentMapping studentMapping) {
        this.repository = repository;
        this.studentMapping = studentMapping;
    }

    public StudentResponseDto createStudent(StudentDto studentDto) {
        return studentMapping.toStudentResponseDto(
                repository.save(
                        studentMapping.toStudent(studentDto)
                )
        );
    }

    public List<StudentResponseDto> findAllStudents() {
        return repository
                .findAll()
                .stream()
                .map(studentMapping::toStudentResponseDto)
                .collect(Collectors.toList());
    }

    public StudentResponseDto findStudentById(int id) {
        return repository
                .findById(id)
                .map(studentMapping::toStudentResponseDto)
                .orElse(null);
    }

    public List<StudentResponseDto> findStudentsByName(String name) {
        return repository.findAllByFirstNameContaining(name).stream()
                .map(studentMapping::toStudentResponseDto)
                .collect(Collectors.toList());
    }
}
