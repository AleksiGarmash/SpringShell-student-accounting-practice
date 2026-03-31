package com.example.student_accounting.event;

import com.example.student_accounting.entity.Student;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class StudentCreateEvent extends ApplicationEvent {

    private final Student student;

    public StudentCreateEvent(Object source, Student student) {
        super(source);
        this.student = student;
    }
}
