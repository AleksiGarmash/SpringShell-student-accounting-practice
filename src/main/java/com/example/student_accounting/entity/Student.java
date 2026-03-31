package com.example.student_accounting.entity;

import lombok.*;

@Getter
@Setter
public class Student {

    private int id;
    private String firstName;
    private String lastName;
    private int age;

    public Student(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("Id: %s | Name: %s | Lastname: %s | Age: %s", id, firstName, lastName, age);
    }
}
