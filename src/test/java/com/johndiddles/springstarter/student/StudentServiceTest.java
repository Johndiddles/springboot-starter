package com.johndiddles.springstarter.student;

import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {

    @InjectMocks
    private StudentService studentService;

    @Mock
    private StudentRepository repository;

    @Mock
    private StudentMapping mapping;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void should_successfully_save_student() {
        StudentDto studentDto = new StudentDto(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                1
        );
        Student student = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                1
        );
        Student savedStudent = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                1
        );
        savedStudent.setId(1);

        when(mapping.toStudent(studentDto)).thenReturn(student);
        when(repository.save(student)).thenReturn(savedStudent);
        when(mapping.toStudentResponseDto(savedStudent)).thenReturn(
                new StudentResponseDto(
                        savedStudent.getFirstName(),
                        savedStudent.getLastName(),
                        savedStudent.getEmail()
                )
        );

        StudentResponseDto responseDto = studentService.createStudent(studentDto);

        assertEquals(responseDto.firstName(), savedStudent.getFirstName());
        assertEquals(responseDto.lastName(), savedStudent.getLastName());
        assertEquals(responseDto.email(), savedStudent.getEmail());

        verify(mapping, times(1)).toStudent(studentDto);
        verify(repository, times(1)).save(student);
        verify(mapping, times(1)).toStudentResponseDto(savedStudent);
    }

    @Test
    public void should_get_all_students_successfully() {
        Student student1 = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                1
        );
        Student student2 = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                2
        );
        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);

        StudentResponseDto response1 = mapping.toStudentResponseDto(student1);
        StudentResponseDto response2 = mapping.toStudentResponseDto(student2);

        List<StudentResponseDto> studentsResponse = new ArrayList<>();
        studentsResponse.add(response1);
        studentsResponse.add(response2);
        when(repository.findAll()).thenReturn(students);
        when(mapping.toStudentResponseDto(any(Student.class))).thenReturn(response1);

//        when(repository.findAll().stream().map(mapping::toStudentResponseDto).collect(Collectors.toList())).thenReturn(studentsResponse);

        List<StudentResponseDto> allStudents = studentService.findAllStudents();

        assertEquals(allStudents, studentsResponse);

    }

    @Test
    public void should_get_student_by_id() {
        int studentId = 1;
        Student student = new Student(
                "John",
                "Doe",
                "john@email.com",
                20,
                1
        );

        when(repository.findById(studentId)).thenReturn(Optional.of(student));
        when(mapping.toStudentResponseDto(student)).thenReturn(new StudentResponseDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        ));
        StudentResponseDto response = studentService.findStudentById(studentId);
        assertEquals(response.firstName(), student.getFirstName());
        assertEquals(response.lastName(), student.getLastName());
        assertEquals(response.email(), student.getEmail());
    }

    @Test
    public void should_get_students_by_name() {
        String name = "John";
        Student student1 = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                10,
                1
        );
        List<Student> students = new ArrayList<>();
        students.add(student1);

        StudentResponseDto response1 = mapping.toStudentResponseDto(student1);

        List<StudentResponseDto> studentsResponse = new ArrayList<>();
        studentsResponse.add(response1);

        when(repository.findAllByFirstNameContaining(name)).thenReturn(students);
        when(mapping.toStudentResponseDto(any(Student.class))).thenReturn(response1);

        List<StudentResponseDto> allStudents = studentService.findStudentsByName(name);

        assertEquals(allStudents, studentsResponse);
        verify(repository, times(1)).findAllByFirstNameContaining(name);
    }
}