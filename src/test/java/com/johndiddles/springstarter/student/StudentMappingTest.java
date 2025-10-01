package com.johndiddles.springstarter.student;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentMappingTest {

    private StudentMapping mapper;

    @BeforeEach
    void setup() {
        mapper = new StudentMapping();
    }

    @Test
    public void shouldMapStudentDtoToStudent() {
        StudentDto studentDto = new StudentDto(
                "John",
                "Adepelumi",
                "john@email.com",
                30,
                1
        );

        Student student = mapper.toStudent(studentDto);

        Assertions.assertEquals(studentDto.firstName(), student.getFirstName());
        Assertions.assertEquals(studentDto.lastName(), student.getLastName());
        Assertions.assertEquals(studentDto.email(), student.getEmail());
        Assertions.assertEquals(studentDto.age(), student.getAge());
    }

    @Test
    public void shouldMapNullStudentDtoToNullExceptionError() {
        var exp = assertThrows(NullPointerException.class, ()-> mapper.toStudent(null));
        assertEquals("The student dto is null", exp.getMessage());
    }

    @Test
    public void shouldMapStudentToStudentResponseDto() {
        Student student = new Student(
                "John",
                "Adepelumi",
                "john@email.com",
                25,
                1
        );


        StudentResponseDto response = mapper.toStudentResponseDto(student);

        assertEquals(response.email(), student.getEmail());
        assertEquals(response.firstName(), student.getFirstName());
    }
}