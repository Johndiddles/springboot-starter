package com.johndiddles.springstarter.student;

import com.johndiddles.springstarter.school.School;
import org.springframework.stereotype.Service;

@Service
public class StudentMapping {
    public Student toStudent(StudentDto dto){
        if(dto == null){
            throw new NullPointerException("The student dto is null");
        }
        var student = new Student();
        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setAge(dto.age());
        var school = new School();
        school.setId(dto.schoolId());
        student.setSchool(school);
        return student;
    }

    public StudentResponseDto toStudentResponseDto(Student student){
        return new StudentResponseDto(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }
}
