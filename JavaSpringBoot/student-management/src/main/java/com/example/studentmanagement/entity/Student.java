package com.example.studentmanagement.entity;

import java.time.LocalDate;

public class Student {
    private Long id;
    private String fullName;
    private String email;
    private LocalDate dateOfBirth;
    private String className;

    public Student() {
    }

    public Student(String fullName, String email, LocalDate dateOfBirth, String className) {
        this.fullName = fullName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.className = className;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long v) {
        id = v;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String v) {
        fullName = v;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String v) {
        email = v;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate v) {
        dateOfBirth = v;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String v) {
        className = v;
    }
}
