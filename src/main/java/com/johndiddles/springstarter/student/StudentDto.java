package com.johndiddles.springstarter.student;

public record StudentDto(
        String firstName,
        String lastName,
        String email,
        int age,
        int schoolId
) {
}
