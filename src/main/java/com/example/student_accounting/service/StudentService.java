package com.example.student_accounting.service;

import com.example.student_accounting.entity.Student;
import com.example.student_accounting.event.StudentCreateEvent;
import com.example.student_accounting.event.StudentDeleteEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private List<Student> studentList = new ArrayList<>();
    private ApplicationEventPublisher publisher;

    public StudentService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public List<Student> getAllStudent() {
        return studentList;
    }

    public Student addStudent(String firstName, String lastName, int age) {
        if (age <= 0 || age > 100) {
            throw new IllegalArgumentException("Age must be  from 1 to 100!");
        }

        Student student = new Student(firstName, lastName, age);

        int id = studentList.size() + 1;
        student.setId(id);

        for (Student s : studentList) {
            if (s.equals(student)) {
                throw new IllegalArgumentException("Student already exist!");
            }
        }

        studentList.add(student);
        publisher.publishEvent(new StudentCreateEvent(this, student));

        return student;
    }

    public boolean deleteById(int id) {
        boolean removed = studentList.removeIf(student -> student.equals(id));

        if (removed) {
            publisher.publishEvent(new StudentDeleteEvent(this, id));
        }

        return removed;
    }

    public void clear() {
        studentList.forEach(student -> publisher.publishEvent( new StudentDeleteEvent(this, student.getId())));
        studentList.clear();
    }
}
