package com.johndiddles.springstarter.student;

import jakarta.validation.constraints.*;

public record StudentDto(
        @NotEmpty(message = "I don't like this")
        String firstName,
        @NotEmpty
        String lastName,
        @NotEmpty
        @Email(message = "Enter a valid email address")
        String email,
        @Min(value = 5, message = "Student cannot be less than 5 years old")
        int age,
        @Positive(message = "Provide a valid school id")
        int schoolId
) {
}
