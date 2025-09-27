package com.johndiddles.springstarter.student;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.johndiddles.springstarter.school.School;
import jakarta.persistence.*;

@Entity
@Table(name= "T_STUDENT")
public class Student {
    @Id
    @GeneratedValue()
    private Integer id;
    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;
    private int age;
    @OneToOne(
            mappedBy = "student",
            cascade = CascadeType.ALL
    )
    private StudentProfile studentProfile;
    @ManyToOne
    @JoinColumn(
            name = "school_id"
    )
    @JsonBackReference
    private School school;



    public Student() {
    }

    public Student(String firstName, String lastName, String email, int age, Integer id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.id = id;
    }


    public StudentProfile getStudentProfile() {
        return studentProfile;
    }
    public School getSchool() {
        return school;
    }

    public Integer getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public int getAge() {
        return age;
    }


    public void setId(Integer id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setStudentProfile(StudentProfile studentProfile) {
        this.studentProfile = studentProfile;
    }


    public void setSchool(School school) {
        this.school = school;
    }
}
